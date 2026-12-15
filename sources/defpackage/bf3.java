package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class bf3 implements zs6 {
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
        this.e = new zqb(this);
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

    public final gn8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            gn8 gn8Var = (gn8) arrayList.get(i);
            if (gn8Var.g()) {
                return gn8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(io8 io8Var) {
        zs6 zs6Var = (zs6) this.f;
        if (zs6Var != null) {
            zs6Var.b(io8Var);
            io8Var = ((zs6) this.f).e();
        }
        ((gh2) this.c).b(io8Var);
    }

    public final void d() {
        ((zqb) this.e).j();
    }

    @Override
    public final io8 e() {
        zs6 zs6Var = (zs6) this.f;
        if (zs6Var != null) {
            return zs6Var.e();
        }
        return (io8) ((gh2) this.c).e;
    }

    @Override
    public final long f() {
        if (this.a) {
            return ((gh2) this.c).f();
        }
        zs6 zs6Var = (zs6) this.f;
        zs6Var.getClass();
        return zs6Var.f();
    }

    @Override
    public final boolean g() {
        if (this.a) {
            return false;
        }
        zs6 zs6Var = (zs6) this.f;
        zs6Var.getClass();
        return zs6Var.g();
    }

    public final void i(ei0 ei0Var) {
        zs6 zs6Var;
        zs6 k = ei0Var.k();
        if (k != null && k != (zs6Var = (zs6) this.f)) {
            if (zs6Var == null) {
                this.f = k;
                this.e = ei0Var;
                k.b((io8) ((gh2) this.c).e);
                return;
            }
            throw new c94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(gn8 gn8Var, int i) {
        h("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(gn8Var);
        zqb zqbVar = (zqb) this.e;
        if (gn8Var == zqbVar.e) {
            zqbVar.e = null;
        }
        if (gn8Var == zqbVar.f) {
            hn8 hn8Var = zqbVar.g;
            View view = zqbVar.h;
            zqbVar.f = null;
            zqbVar.g = null;
            zqbVar.h = null;
            crb crbVar = zqbVar.c;
            if (crbVar != null) {
                crbVar.a(null, null);
            }
            if (hn8Var != null) {
                SurfaceTexture surfaceTexture = hn8Var.a;
                hn8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                gn8Var.a.s0(view);
            }
            LaunchActivity launchActivity = zqbVar.b;
            if (launchActivity != null && zqbVar.i && bm.I1(launchActivity)) {
                zqbVar.b.moveTaskToBack(false);
            }
            zqbVar.i = false;
            t86 t86Var = zqbVar.d;
            if (t86Var != null) {
                t86Var.b(false);
            }
        }
        d();
    }

    public final gn8 k(dn8 dn8Var) {
        gn8 gn8Var = new gn8(this, dn8Var);
        ((ArrayList) this.c).add(gn8Var);
        h("register " + dn8Var);
        d();
        return gn8Var;
    }

    public bf3(aa4 aa4Var, wqb wqbVar) {
        this.d = aa4Var;
        ?? obj = new Object();
        obj.d = wqbVar;
        obj.e = io8.d;
        this.c = obj;
        this.a = true;
    }
}
