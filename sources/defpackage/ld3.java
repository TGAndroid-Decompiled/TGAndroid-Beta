package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ld3 implements np6 {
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
        this.e = new amb(this);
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

    public final aj8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            aj8 aj8Var = (aj8) arrayList.get(i);
            if (aj8Var.g()) {
                return aj8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(ck8 ck8Var) {
        np6 np6Var = (np6) this.f;
        if (np6Var != null) {
            np6Var.c(ck8Var);
            ck8Var = ((np6) this.f).i();
        }
        ((cg2) this.c).c(ck8Var);
    }

    public final void d() {
        ((amb) this.e).j();
    }

    public final void f(fh0 fh0Var) {
        np6 np6Var;
        np6 h2 = fh0Var.h();
        if (h2 != null && h2 != (np6Var = (np6) this.f)) {
            if (np6Var == null) {
                this.f = h2;
                this.e = fh0Var;
                h2.c((ck8) ((cg2) this.c).e);
                return;
            }
            throw new l74(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(aj8 aj8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(aj8Var);
        amb ambVar = (amb) this.e;
        if (aj8Var == ambVar.e) {
            ambVar.e = null;
        }
        if (aj8Var == ambVar.f) {
            bj8 bj8Var = ambVar.g;
            View view = ambVar.h;
            ambVar.f = null;
            ambVar.g = null;
            ambVar.h = null;
            dmb dmbVar = ambVar.c;
            if (dmbVar != null) {
                dmbVar.a(null, null);
            }
            if (bj8Var != null) {
                SurfaceTexture surfaceTexture = bj8Var.a;
                bj8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                aj8Var.a.G(view);
            }
            LaunchActivity launchActivity = ambVar.b;
            if (launchActivity != null && ambVar.i && gl.G1(launchActivity)) {
                ambVar.b.moveTaskToBack(false);
            }
            ambVar.i = false;
            h56 h56Var = ambVar.d;
            if (h56Var != null) {
                h56Var.b(false);
            }
        }
        d();
    }

    public final aj8 h(xi8 xi8Var) {
        aj8 aj8Var = new aj8(this, xi8Var);
        ((ArrayList) this.c).add(aj8Var);
        e("register " + xi8Var);
        d();
        return aj8Var;
    }

    @Override
    public final ck8 i() {
        np6 np6Var = (np6) this.f;
        if (np6Var != null) {
            return np6Var.i();
        }
        return (ck8) ((cg2) this.c).e;
    }

    @Override
    public final long j() {
        if (this.a) {
            return ((cg2) this.c).j();
        }
        np6 np6Var = (np6) this.f;
        np6Var.getClass();
        return np6Var.j();
    }

    @Override
    public final boolean k() {
        if (this.a) {
            return false;
        }
        np6 np6Var = (np6) this.f;
        np6Var.getClass();
        return np6Var.k();
    }

    public ld3(j84 j84Var, xlb xlbVar) {
        this.d = j84Var;
        ?? obj = new Object();
        obj.d = xlbVar;
        obj.e = ck8.d;
        this.c = obj;
        this.a = true;
    }
}
