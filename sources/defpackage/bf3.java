package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class bf3 implements ct6 {
    public static bf3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public bf3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new frb(this);
    }

    public static bf3 c() {
        bf3 bf3Var = h;
        if (bf3Var == null) {
            bf3 bf3Var2 = new bf3();
            h = bf3Var2;
            return bf3Var2;
        }
        return bf3Var;
    }

    public static void h(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final jn8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            jn8 jn8Var = (jn8) arrayList.get(i);
            if (jn8Var.g()) {
                return jn8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(lo8 lo8Var) {
        ct6 ct6Var = (ct6) this.f;
        if (ct6Var != null) {
            ct6Var.b(lo8Var);
            lo8Var = ((ct6) this.f).e();
        }
        ((gh2) this.c).b(lo8Var);
    }

    public final void d() {
        ((frb) this.e).j();
    }

    @Override
    public final lo8 e() {
        ct6 ct6Var = (ct6) this.f;
        if (ct6Var != null) {
            return ct6Var.e();
        }
        return (lo8) ((gh2) this.c).e;
    }

    @Override
    public final long f() {
        if (this.a) {
            return ((gh2) this.c).f();
        }
        ct6 ct6Var = (ct6) this.f;
        ct6Var.getClass();
        return ct6Var.f();
    }

    @Override
    public final boolean g() {
        if (this.a) {
            return false;
        }
        ct6 ct6Var = (ct6) this.f;
        ct6Var.getClass();
        return ct6Var.g();
    }

    public final void i(ei0 ei0Var) {
        ct6 ct6Var;
        ct6 k = ei0Var.k();
        if (k != null && k != (ct6Var = (ct6) this.f)) {
            if (ct6Var == null) {
                this.f = k;
                this.e = ei0Var;
                k.b((lo8) ((gh2) this.c).e);
                return;
            }
            throw new d94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(jn8 jn8Var, int i) {
        h("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(jn8Var);
        frb frbVar = (frb) this.e;
        if (jn8Var == frbVar.e) {
            frbVar.e = null;
        }
        if (jn8Var == frbVar.f) {
            kn8 kn8Var = frbVar.g;
            View view = frbVar.h;
            frbVar.f = null;
            frbVar.g = null;
            frbVar.h = null;
            irb irbVar = frbVar.c;
            if (irbVar != null) {
                irbVar.a(null, null);
            }
            if (kn8Var != null) {
                SurfaceTexture surfaceTexture = kn8Var.a;
                kn8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                jn8Var.a.s0(view);
            }
            LaunchActivity launchActivity = frbVar.b;
            if (launchActivity != null && frbVar.i && bm.I1(launchActivity)) {
                frbVar.b.moveTaskToBack(false);
            }
            frbVar.i = false;
            w86 w86Var = frbVar.d;
            if (w86Var != null) {
                w86Var.b(false);
            }
        }
        d();
    }

    public final jn8 k(gn8 gn8Var) {
        jn8 jn8Var = new jn8(this, gn8Var);
        ((ArrayList) this.c).add(jn8Var);
        h("register " + gn8Var);
        d();
        return jn8Var;
    }

    public bf3(ba4 ba4Var, crb crbVar) {
        this.d = ba4Var;
        ?? obj = new Object();
        obj.d = crbVar;
        obj.e = lo8.d;
        this.c = obj;
        this.a = true;
    }
}
