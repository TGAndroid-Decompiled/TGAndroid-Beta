package defpackage;

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;
public final class ex extends cz0 {
    @Override
    public final String b() {
        sw0 sw0Var = this.b;
        if (sw0Var != null && !TextUtils.isEmpty(sw0Var.getTitle())) {
            return this.b.getTitle();
        }
        return super.b();
    }

    public final void c(k kVar) {
        if (kVar != null) {
            j jVar = kVar.f;
            jVar.J();
            this.b = jVar.getWebView();
            this.d = jVar.getProxy();
            sw0 sw0Var = this.b;
            if (sw0Var != null) {
                sw0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
