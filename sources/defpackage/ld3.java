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
        this.e = new xlb(this);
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

    public final yi8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            yi8 yi8Var = (yi8) arrayList.get(i);
            if (yi8Var.g()) {
                return yi8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(ak8 ak8Var) {
        mp6 mp6Var = (mp6) this.f;
        if (mp6Var != null) {
            mp6Var.c(ak8Var);
            ak8Var = ((mp6) this.f).i();
        }
        ((cg2) this.c).c(ak8Var);
    }

    public final void d() {
        ((xlb) this.e).j();
    }

    public final void f(fh0 fh0Var) {
        mp6 mp6Var;
        mp6 h2 = fh0Var.h();
        if (h2 != null && h2 != (mp6Var = (mp6) this.f)) {
            if (mp6Var == null) {
                this.f = h2;
                this.e = fh0Var;
                h2.c((ak8) ((cg2) this.c).e);
                return;
            }
            throw new k74(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(yi8 yi8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(yi8Var);
        xlb xlbVar = (xlb) this.e;
        if (yi8Var == xlbVar.e) {
            xlbVar.e = null;
        }
        if (yi8Var == xlbVar.f) {
            zi8 zi8Var = xlbVar.g;
            View view = xlbVar.h;
            xlbVar.f = null;
            xlbVar.g = null;
            xlbVar.h = null;
            amb ambVar = xlbVar.c;
            if (ambVar != null) {
                ambVar.a(null, null);
            }
            if (zi8Var != null) {
                SurfaceTexture surfaceTexture = zi8Var.a;
                zi8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                yi8Var.a.G(view);
            }
            LaunchActivity launchActivity = xlbVar.b;
            if (launchActivity != null && xlbVar.i && gl.G1(launchActivity)) {
                xlbVar.b.moveTaskToBack(false);
            }
            xlbVar.i = false;
            g56 g56Var = xlbVar.d;
            if (g56Var != null) {
                g56Var.b(false);
            }
        }
        d();
    }

    public final yi8 h(ui8 ui8Var) {
        yi8 yi8Var = new yi8(this, ui8Var);
        ((ArrayList) this.c).add(yi8Var);
        e("register " + ui8Var);
        d();
        return yi8Var;
    }

    @Override
    public final ak8 i() {
        mp6 mp6Var = (mp6) this.f;
        if (mp6Var != null) {
            return mp6Var.i();
        }
        return (ak8) ((cg2) this.c).e;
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

    public ld3(i84 i84Var, ulb ulbVar) {
        this.d = i84Var;
        ?? obj = new Object();
        obj.d = ulbVar;
        obj.e = ak8.d;
        this.c = obj;
        this.a = true;
    }
}
