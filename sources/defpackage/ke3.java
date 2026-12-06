package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ke3 implements yq6 {
    public static ke3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ke3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new pob(this);
    }

    public static ke3 b() {
        ke3 ke3Var = h;
        if (ke3Var == null) {
            ke3 ke3Var2 = new ke3();
            h = ke3Var2;
            return ke3Var2;
        }
        return ke3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final gl8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            gl8 gl8Var = (gl8) arrayList.get(i);
            if (gl8Var.g()) {
                return gl8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(im8 im8Var) {
        yq6 yq6Var = (yq6) this.f;
        if (yq6Var != null) {
            yq6Var.c(im8Var);
            im8Var = ((yq6) this.f).j();
        }
        ((ug2) this.c).c(im8Var);
    }

    public final void d() {
        ((pob) this.e).j();
    }

    public final void f(yh0 yh0Var) {
        yq6 yq6Var;
        yq6 h2 = yh0Var.h();
        if (h2 != null && h2 != (yq6Var = (yq6) this.f)) {
            if (yq6Var == null) {
                this.f = h2;
                this.e = yh0Var;
                h2.c((im8) ((ug2) this.c).e);
                return;
            }
            throw new j84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(gl8 gl8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(gl8Var);
        pob pobVar = (pob) this.e;
        if (gl8Var == pobVar.e) {
            pobVar.e = null;
        }
        if (gl8Var == pobVar.f) {
            hl8 hl8Var = pobVar.g;
            View view = pobVar.h;
            pobVar.f = null;
            pobVar.g = null;
            pobVar.h = null;
            sob sobVar = pobVar.c;
            if (sobVar != null) {
                sobVar.a(null, null);
            }
            if (hl8Var != null) {
                SurfaceTexture surfaceTexture = hl8Var.a;
                hl8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                gl8Var.a.P(view);
            }
            LaunchActivity launchActivity = pobVar.b;
            if (launchActivity != null && pobVar.i && ul.H1(launchActivity)) {
                pobVar.b.moveTaskToBack(false);
            }
            pobVar.i = false;
            q66 q66Var = pobVar.d;
            if (q66Var != null) {
                q66Var.b(false);
            }
        }
        d();
    }

    public final gl8 h(dl8 dl8Var) {
        gl8 gl8Var = new gl8(this, dl8Var);
        ((ArrayList) this.c).add(gl8Var);
        e("register " + dl8Var);
        d();
        return gl8Var;
    }

    @Override
    public final im8 j() {
        yq6 yq6Var = (yq6) this.f;
        if (yq6Var != null) {
            return yq6Var.j();
        }
        return (im8) ((ug2) this.c).e;
    }

    @Override
    public final long k() {
        if (this.a) {
            return ((ug2) this.c).k();
        }
        yq6 yq6Var = (yq6) this.f;
        yq6Var.getClass();
        return yq6Var.k();
    }

    @Override
    public final boolean l() {
        if (this.a) {
            return false;
        }
        yq6 yq6Var = (yq6) this.f;
        yq6Var.getClass();
        return yq6Var.l();
    }

    public ke3(h94 h94Var, mob mobVar) {
        this.d = h94Var;
        ?? obj = new Object();
        obj.d = mobVar;
        obj.e = im8.d;
        this.c = obj;
        this.a = true;
    }
}
