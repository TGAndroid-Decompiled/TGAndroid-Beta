package defpackage;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class pw implements hmd {
    public final j a;

    public pw(j jVar) {
        this.a = jVar;
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.V.addView(oVar.U, mgf.c(-1.0f, -1));
            oVar.V.setVisibility(0);
            oVar.V.a(f, i);
            oVar.J0 = jVar.b;
            oVar.T.addView(view, mgf.c(-1.0f, -1));
            oVar.T.setVisibility(0);
        } else {
            oVar.V.removeView(oVar.U);
            oVar.J0 = null;
            oVar.V.setVisibility(8);
            oVar.T.setVisibility(4);
        }
        return oVar.U;
    }

    @Override
    public final void d(float f) {
        this.a.y.V.a(f, 0);
    }

    @Override
    public final void e() {
        this.a.a.setVisibility(0);
        this.a.b.setVisibility(4);
        this.a.b.g(null, null, null, null, false);
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", a.b.getPackageName());
        j jVar = this.a;
        jVar.a.loadUrl(jVar.w.url, hashMap);
    }

    @Override
    public final TextureView f(View view, boolean z, int i, int i2, boolean z2) {
        return null;
    }

    @Override
    public final void g(kmd kmdVar, boolean z) {
        o oVar = this.a.y;
        if (z) {
            kmd kmdVar2 = oVar.I0;
            if (kmdVar2 != null && kmdVar2 != kmdVar) {
                kmdVar2.a.f0();
                kmdVar2.n();
                kmdVar2.j0.d(true, true);
            }
            oVar.I0 = kmdVar;
            try {
                oVar.P.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        if (oVar.I0 == kmdVar) {
            oVar.I0 = null;
        }
        try {
            oVar.P.getWindow().clearFlags(128);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final ViewGroup h() {
        return null;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void a(boolean z, dmd dmdVar, float f, boolean z2) {
    }
}
