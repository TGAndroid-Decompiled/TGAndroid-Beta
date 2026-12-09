package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class pe3 implements ds6 {
    public static pe3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public pe3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new lpb(this);
    }

    public static pe3 b() {
        pe3 pe3Var = h;
        if (pe3Var == null) {
            pe3 pe3Var2 = new pe3();
            h = pe3Var2;
            return pe3Var2;
        }
        return pe3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final nm8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            nm8 nm8Var = (nm8) arrayList.get(i);
            if (nm8Var.g()) {
                return nm8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(pn8 pn8Var) {
        ds6 ds6Var = (ds6) this.f;
        if (ds6Var != null) {
            ds6Var.c(pn8Var);
            pn8Var = ((ds6) this.f).j();
        }
        ((yg2) this.c).c(pn8Var);
    }

    public final void d() {
        ((lpb) this.e).j();
    }

    public final void f(di0 di0Var) {
        ds6 ds6Var;
        ds6 h2 = di0Var.h();
        if (h2 != null && h2 != (ds6Var = (ds6) this.f)) {
            if (ds6Var == null) {
                this.f = h2;
                this.e = di0Var;
                h2.c((pn8) ((yg2) this.c).e);
                return;
            }
            throw new n84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(nm8 nm8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(nm8Var);
        lpb lpbVar = (lpb) this.e;
        if (nm8Var == lpbVar.e) {
            lpbVar.e = null;
        }
        if (nm8Var == lpbVar.f) {
            om8 om8Var = lpbVar.g;
            View view = lpbVar.h;
            lpbVar.f = null;
            lpbVar.g = null;
            lpbVar.h = null;
            opb opbVar = lpbVar.c;
            if (opbVar != null) {
                opbVar.a(null, null);
            }
            if (om8Var != null) {
                SurfaceTexture surfaceTexture = om8Var.a;
                om8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                nm8Var.a.P(view);
            }
            LaunchActivity launchActivity = lpbVar.b;
            if (launchActivity != null && lpbVar.i && bm.I1(launchActivity)) {
                lpbVar.b.moveTaskToBack(false);
            }
            lpbVar.i = false;
            x76 x76Var = lpbVar.d;
            if (x76Var != null) {
                x76Var.b(false);
            }
        }
        d();
    }

    public final nm8 h(km8 km8Var) {
        nm8 nm8Var = new nm8(this, km8Var);
        ((ArrayList) this.c).add(nm8Var);
        e("register " + km8Var);
        d();
        return nm8Var;
    }

    @Override
    public final pn8 j() {
        ds6 ds6Var = (ds6) this.f;
        if (ds6Var != null) {
            return ds6Var.j();
        }
        return (pn8) ((yg2) this.c).e;
    }

    @Override
    public final long k() {
        if (this.a) {
            return ((yg2) this.c).k();
        }
        ds6 ds6Var = (ds6) this.f;
        ds6Var.getClass();
        return ds6Var.k();
    }

    @Override
    public final boolean l() {
        if (this.a) {
            return false;
        }
        ds6 ds6Var = (ds6) this.f;
        ds6Var.getClass();
        return ds6Var.l();
    }

    public pe3(l94 l94Var, ipb ipbVar) {
        this.d = l94Var;
        ?? obj = new Object();
        obj.d = ipbVar;
        obj.e = pn8.d;
        this.c = obj;
        this.a = true;
    }
}
