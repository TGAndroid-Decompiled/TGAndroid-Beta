package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class oc3 implements mn6 {
    public static oc3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public oc3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ojb(this);
    }

    public static oc3 b() {
        oc3 oc3Var = h;
        if (oc3Var == null) {
            oc3 oc3Var2 = new oc3();
            h = oc3Var2;
            return oc3Var2;
        }
        return oc3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final og8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            og8 og8Var = (og8) arrayList.get(i);
            if (og8Var.g()) {
                return og8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(qh8 qh8Var) {
        mn6 mn6Var = (mn6) this.f;
        if (mn6Var != null) {
            mn6Var.c(qh8Var);
            qh8Var = ((mn6) this.f).f();
        }
        ((if2) this.c).c(qh8Var);
    }

    public final void d() {
        ((ojb) this.e).j();
    }

    @Override
    public final qh8 f() {
        mn6 mn6Var = (mn6) this.f;
        if (mn6Var != null) {
            return mn6Var.f();
        }
        return (qh8) ((if2) this.c).e;
    }

    @Override
    public final long g() {
        if (this.a) {
            return ((if2) this.c).g();
        }
        mn6 mn6Var = (mn6) this.f;
        mn6Var.getClass();
        return mn6Var.g();
    }

    @Override
    public final boolean h() {
        if (this.a) {
            return false;
        }
        mn6 mn6Var = (mn6) this.f;
        mn6Var.getClass();
        return mn6Var.h();
    }

    public final void i(vg0 vg0Var) {
        mn6 mn6Var;
        mn6 k = vg0Var.k();
        if (k != null && k != (mn6Var = (mn6) this.f)) {
            if (mn6Var == null) {
                this.f = k;
                this.e = vg0Var;
                k.c((qh8) ((if2) this.c).e);
                return;
            }
            throw new n64(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(og8 og8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(og8Var);
        ojb ojbVar = (ojb) this.e;
        if (og8Var == ojbVar.e) {
            ojbVar.e = null;
        }
        if (og8Var == ojbVar.f) {
            pg8 pg8Var = ojbVar.g;
            View view = ojbVar.h;
            ojbVar.f = null;
            ojbVar.g = null;
            ojbVar.h = null;
            rjb rjbVar = ojbVar.c;
            if (rjbVar != null) {
                rjbVar.a(null, null);
            }
            if (pg8Var != null) {
                SurfaceTexture surfaceTexture = pg8Var.a;
                pg8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                og8Var.a.L(view);
            }
            LaunchActivity launchActivity = ojbVar.b;
            if (launchActivity != null && ojbVar.i && gl.G1(launchActivity)) {
                ojbVar.b.moveTaskToBack(false);
            }
            ojbVar.i = false;
            g36 g36Var = ojbVar.d;
            if (g36Var != null) {
                g36Var.b(false);
            }
        }
        d();
    }

    public final og8 k(lg8 lg8Var) {
        og8 og8Var = new og8(this, lg8Var);
        ((ArrayList) this.c).add(og8Var);
        e("register " + lg8Var);
        d();
        return og8Var;
    }

    public oc3(l74 l74Var, ljb ljbVar) {
        this.d = l74Var;
        ?? obj = new Object();
        obj.d = ljbVar;
        obj.e = qh8.d;
        this.c = obj;
        this.a = true;
    }
}
