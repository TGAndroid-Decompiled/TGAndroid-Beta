package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ld3 implements mp6 {
    public static ld3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ld3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new bmb(this);
    }

    public static ld3 b() {
        ld3 ld3Var = h;
        if (ld3Var == null) {
            ld3 ld3Var2 = new ld3();
            h = ld3Var2;
            return ld3Var2;
        }
        return ld3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final cj8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            cj8 cj8Var = (cj8) arrayList.get(i);
            if (cj8Var.g()) {
                return cj8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(ek8 ek8Var) {
        mp6 mp6Var = (mp6) this.f;
        if (mp6Var != null) {
            mp6Var.c(ek8Var);
            ek8Var = ((mp6) this.f).i();
        }
        ((cg2) this.c).c(ek8Var);
    }

    public final void d() {
        ((bmb) this.e).j();
    }

    public final void f(fh0 fh0Var) {
        mp6 mp6Var;
        mp6 h2 = fh0Var.h();
        if (h2 != null && h2 != (mp6Var = (mp6) this.f)) {
            if (mp6Var == null) {
                this.f = h2;
                this.e = fh0Var;
                h2.c((ek8) ((cg2) this.c).e);
                return;
            }
            throw new k74(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(cj8 cj8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(cj8Var);
        bmb bmbVar = (bmb) this.e;
        if (cj8Var == bmbVar.e) {
            bmbVar.e = null;
        }
        if (cj8Var == bmbVar.f) {
            dj8 dj8Var = bmbVar.g;
            View view = bmbVar.h;
            bmbVar.f = null;
            bmbVar.g = null;
            bmbVar.h = null;
            emb embVar = bmbVar.c;
            if (embVar != null) {
                embVar.a(null, null);
            }
            if (dj8Var != null) {
                SurfaceTexture surfaceTexture = dj8Var.a;
                dj8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                cj8Var.a.G(view);
            }
            LaunchActivity launchActivity = bmbVar.b;
            if (launchActivity != null && bmbVar.i && gl.G1(launchActivity)) {
                bmbVar.b.moveTaskToBack(false);
            }
            bmbVar.i = false;
            g56 g56Var = bmbVar.d;
            if (g56Var != null) {
                g56Var.b(false);
            }
        }
        d();
    }

    public final cj8 h(yi8 yi8Var) {
        cj8 cj8Var = new cj8(this, yi8Var);
        ((ArrayList) this.c).add(cj8Var);
        e("register " + yi8Var);
        d();
        return cj8Var;
    }

    @Override
    public final ek8 i() {
        mp6 mp6Var = (mp6) this.f;
        if (mp6Var != null) {
            return mp6Var.i();
        }
        return (ek8) ((cg2) this.c).e;
    }

    @Override
    public final long j() {
        if (this.a) {
            return ((cg2) this.c).j();
        }
        mp6 mp6Var = (mp6) this.f;
        mp6Var.getClass();
        return mp6Var.j();
    }

    @Override
    public final boolean k() {
        if (this.a) {
            return false;
        }
        mp6 mp6Var = (mp6) this.f;
        mp6Var.getClass();
        return mp6Var.k();
    }

    public ld3(i84 i84Var, ylb ylbVar) {
        this.d = i84Var;
        ?? obj = new Object();
        obj.d = ylbVar;
        obj.e = ek8.d;
        this.c = obj;
        this.a = true;
    }
}
