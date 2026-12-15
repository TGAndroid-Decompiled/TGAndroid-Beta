package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class bf3 implements at6 {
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
        this.e = new drb(this);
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

    public final hn8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            hn8 hn8Var = (hn8) arrayList.get(i);
            if (hn8Var.g()) {
                return hn8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(jo8 jo8Var) {
        at6 at6Var = (at6) this.f;
        if (at6Var != null) {
            at6Var.b(jo8Var);
            jo8Var = ((at6) this.f).e();
        }
        ((gh2) this.c).b(jo8Var);
    }

    public final void d() {
        ((drb) this.e).j();
    }

    @Override
    public final jo8 e() {
        at6 at6Var = (at6) this.f;
        if (at6Var != null) {
            return at6Var.e();
        }
        return (jo8) ((gh2) this.c).e;
    }

    @Override
    public final long f() {
        if (this.a) {
            return ((gh2) this.c).f();
        }
        at6 at6Var = (at6) this.f;
        at6Var.getClass();
        return at6Var.f();
    }

    @Override
    public final boolean g() {
        if (this.a) {
            return false;
        }
        at6 at6Var = (at6) this.f;
        at6Var.getClass();
        return at6Var.g();
    }

    public final void i(ei0 ei0Var) {
        at6 at6Var;
        at6 k = ei0Var.k();
        if (k != null && k != (at6Var = (at6) this.f)) {
            if (at6Var == null) {
                this.f = k;
                this.e = ei0Var;
                k.b((jo8) ((gh2) this.c).e);
                return;
            }
            throw new d94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(hn8 hn8Var, int i) {
        h("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(hn8Var);
        drb drbVar = (drb) this.e;
        if (hn8Var == drbVar.e) {
            drbVar.e = null;
        }
        if (hn8Var == drbVar.f) {
            in8 in8Var = drbVar.g;
            View view = drbVar.h;
            drbVar.f = null;
            drbVar.g = null;
            drbVar.h = null;
            grb grbVar = drbVar.c;
            if (grbVar != null) {
                grbVar.a(null, null);
            }
            if (in8Var != null) {
                SurfaceTexture surfaceTexture = in8Var.a;
                in8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                hn8Var.a.s0(view);
            }
            LaunchActivity launchActivity = drbVar.b;
            if (launchActivity != null && drbVar.i && bm.I1(launchActivity)) {
                drbVar.b.moveTaskToBack(false);
            }
            drbVar.i = false;
            u86 u86Var = drbVar.d;
            if (u86Var != null) {
                u86Var.b(false);
            }
        }
        d();
    }

    public final hn8 k(en8 en8Var) {
        hn8 hn8Var = new hn8(this, en8Var);
        ((ArrayList) this.c).add(hn8Var);
        h("register " + en8Var);
        d();
        return hn8Var;
    }

    public bf3(ba4 ba4Var, arb arbVar) {
        this.d = ba4Var;
        ?? obj = new Object();
        obj.d = arbVar;
        obj.e = jo8.d;
        this.c = obj;
        this.a = true;
    }
}
