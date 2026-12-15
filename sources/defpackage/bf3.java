package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class bf3 implements xs6 {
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
        this.e = new sqb(this);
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

    public final dn8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            dn8 dn8Var = (dn8) arrayList.get(i);
            if (dn8Var.g()) {
                return dn8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(fo8 fo8Var) {
        xs6 xs6Var = (xs6) this.f;
        if (xs6Var != null) {
            xs6Var.b(fo8Var);
            fo8Var = ((xs6) this.f).e();
        }
        ((gh2) this.c).b(fo8Var);
    }

    public final void d() {
        ((sqb) this.e).j();
    }

    @Override
    public final fo8 e() {
        xs6 xs6Var = (xs6) this.f;
        if (xs6Var != null) {
            return xs6Var.e();
        }
        return (fo8) ((gh2) this.c).e;
    }

    @Override
    public final long f() {
        if (this.a) {
            return ((gh2) this.c).f();
        }
        xs6 xs6Var = (xs6) this.f;
        xs6Var.getClass();
        return xs6Var.f();
    }

    @Override
    public final boolean g() {
        if (this.a) {
            return false;
        }
        xs6 xs6Var = (xs6) this.f;
        xs6Var.getClass();
        return xs6Var.g();
    }

    public final void i(ei0 ei0Var) {
        xs6 xs6Var;
        xs6 k = ei0Var.k();
        if (k != null && k != (xs6Var = (xs6) this.f)) {
            if (xs6Var == null) {
                this.f = k;
                this.e = ei0Var;
                k.b((fo8) ((gh2) this.c).e);
                return;
            }
            throw new a94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(dn8 dn8Var, int i) {
        h("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(dn8Var);
        sqb sqbVar = (sqb) this.e;
        if (dn8Var == sqbVar.e) {
            sqbVar.e = null;
        }
        if (dn8Var == sqbVar.f) {
            en8 en8Var = sqbVar.g;
            View view = sqbVar.h;
            sqbVar.f = null;
            sqbVar.g = null;
            sqbVar.h = null;
            vqb vqbVar = sqbVar.c;
            if (vqbVar != null) {
                vqbVar.a(null, null);
            }
            if (en8Var != null) {
                SurfaceTexture surfaceTexture = en8Var.a;
                en8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                dn8Var.a.s0(view);
            }
            LaunchActivity launchActivity = sqbVar.b;
            if (launchActivity != null && sqbVar.i && bm.I1(launchActivity)) {
                sqbVar.b.moveTaskToBack(false);
            }
            sqbVar.i = false;
            r86 r86Var = sqbVar.d;
            if (r86Var != null) {
                r86Var.b(false);
            }
        }
        d();
    }

    public final dn8 k(an8 an8Var) {
        dn8 dn8Var = new dn8(this, an8Var);
        ((ArrayList) this.c).add(dn8Var);
        h("register " + an8Var);
        d();
        return dn8Var;
    }

    public bf3(y94 y94Var, pqb pqbVar) {
        this.d = y94Var;
        ?? obj = new Object();
        obj.d = pqbVar;
        obj.e = fo8.d;
        this.c = obj;
        this.a = true;
    }
}
