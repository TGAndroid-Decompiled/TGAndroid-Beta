package defpackage;

import android.text.TextUtils;
import org.telegram.ui.j;
import org.telegram.ui.k;
public final class ix extends nz0 {
    @Override
    public final String b() {
        cx0 cx0Var = this.b;
        if (cx0Var != null && !TextUtils.isEmpty(cx0Var.getTitle())) {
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
            cx0 cx0Var = this.b;
            if (cx0Var != null) {
                cx0Var.onPause();
                this.E = this.b.getTitle();
                this.F = this.b.getFavicon();
                this.x = this.b.getUrl();
                this.q = kVar.x;
                this.r = kVar.y;
            }
        }
    }
}
