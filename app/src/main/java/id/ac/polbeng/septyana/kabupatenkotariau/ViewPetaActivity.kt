package id.ac.polbeng.septyana.kabupatenkotariau

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.twocoffeesoneteam.glidetovectoryou.GlideToVectorYou
import id.ac.polbeng.septyana.kabupatenkotariau.databinding.ActivityViewPetaBinding

class ViewPetaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewPetaBinding

    companion object {
        const val EXTRA_URL_PETA = "extra_url_peta"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewPetaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val urlPeta = intent.getStringExtra(EXTRA_URL_PETA)

        if (urlPeta != null) {
            GlideToVectorYou
                .init()
                .with(this)
                .load(
                    Uri.parse(urlPeta),
                    binding.imgItemPhoto
                )
        }
    }
}