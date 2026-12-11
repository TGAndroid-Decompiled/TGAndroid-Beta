package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ne3 implements cs6 {
    public static ne3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ne3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new hpb(this);
    }

    public static ne3 b() {
        ne3 ne3Var = h;
        if (ne3Var == null) {
            ne3 ne3Var2 = new ne3();
            h = ne3Var2;
            return ne3Var2;
        }
        return ne3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final dm8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            dm8 dm8Var = (dm8) arrayList.get(i);
            if (dm8Var.g()) {
                return dm8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(fn8 fn8Var) {
        cs6 cs6Var = (cs6) this.f;
        if (cs6Var != null) {
            cs6Var.c(fn8Var);
            fn8Var = ((cs6) this.f).j();
        }
        ((xg2) this.c).c(fn8Var);
    }

    public final void d() {
        ((hpb) this.e).j();
    }

    public final void f(ei0 ei0Var) {
        cs6 cs6Var;
        cs6 h2 = ei0Var.h();
        if (h2 != null && h2 != (cs6Var = (cs6) this.f)) {
            if (cs6Var == null) {
                this.f = h2;
                this.e = ei0Var;
                h2.c((fn8) ((xg2) this.c).e);
                return;
            }
            throw new m84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(dm8 dm8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(dm8Var);
        hpb hpbVar = (hpb) this.e;
        if (dm8Var == hpbVar.e) {
            hpbVar.e = null;
        }
        if (dm8Var == hpbVar.f) {
            em8 em8Var = hpbVar.g;
            View view = hpbVar.h;
            hpbVar.f = null;
            hpbVar.g = null;
            hpbVar.h = null;
            kpb kpbVar = hpbVar.c;
            if (kpbVar != null) {
                kpbVar.a(null, null);
            }
            if (em8Var != null) {
                SurfaceTexture surfaceTexture = em8Var.a;
                em8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                dm8Var.a.N(view);
            }
            LaunchActivity launchActivity = hpbVar.b;
            if (launchActivity != null && hpbVar.i && am.I1(launchActivity)) {
                hpbVar.b.moveTaskToBack(false);
            }
            hpbVar.i = false;
            v76 v76Var = hpbVar.d;
            if (v76Var != null) {
                v76Var.b(false);
            }
        }
        d();
    }

    public final dm8 h(am8 am8Var) {
        dm8 dm8Var = new dm8(this, am8Var);
        ((ArrayList) this.c).add(dm8Var);
        e("register " + am8Var);
        d();
        return dm8Var;
    }

    @Override
    public final fn8 j() {
        cs6 cs6Var = (cs6) this.f;
        if (cs6Var != null) {
            return cs6Var.j();
        }
        return (fn8) ((xg2) this.c).e;
    }

    @Override
    public final long k() {
        if (this.a) {
            return ((xg2) this.c).k();
        }
        cs6 cs6Var = (cs6) this.f;
        cs6Var.getClass();
        return cs6Var.k();
    }

    @Override
    public final boolean l() {
        if (this.a) {
            return false;
        }
        cs6 cs6Var = (cs6) this.f;
        cs6Var.getClass();
        return cs6Var.l();
    }

    public ne3(k94 k94Var, epb epbVar) {
        this.d = k94Var;
        ?? obj = new Object();
        obj.d = epbVar;
        obj.e = fn8.d;
        this.c = obj;
        this.a = true;
    }
}
