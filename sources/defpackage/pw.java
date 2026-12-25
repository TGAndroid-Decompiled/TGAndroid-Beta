package defpackage;

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.ui.j;
import org.telegram.ui.o;
public final class pw implements ykd {
    public final j a;

    public pw(j jVar) {
        this.a = jVar;
    }

    @Override
    public final TextureView b(View view, boolean z, float f, int i, boolean z2) {
        j jVar = this.a;
        o oVar = jVar.y;
        if (z) {
            oVar.V.addView(oVar.U, eff.c(-1.0f, -1));
            oVar.V.setVisibility(0);
            oVar.V.a(f, i);
            oVar.J0 = jVar.b;
            oVar.T.addView(view, eff.c(-1.0f, -1));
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
    public final void g(bld bldVar, boolean z) {
        o oVar = this.a.y;
        if (z) {
            bld bldVar2 = oVar.I0;
            if (bldVar2 != null && bldVar2 != bldVar) {
                bldVar2.a.f0();
                bldVar2.n();
                bldVar2.j0.d(true, true);
            }
            oVar.I0 = bldVar;
            try {
                oVar.P.getWindow().addFlags(128);
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        if (oVar.I0 == bldVar) {
            oVar.I0 = null;
        }
        try {
            oVar.P.getWindow().clearFlags(128);
        } catch (Exception e2) {
            rk4.g(e2, true);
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
    public final void a(boolean z, ukd ukdVar, float f, boolean z2) {
    }
}
