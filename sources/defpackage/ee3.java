package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ee3 implements sq6 {
    public static ee3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ee3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new hob(this);
    }

    public static ee3 b() {
        ee3 ee3Var = h;
        if (ee3Var == null) {
            ee3 ee3Var2 = new ee3();
            h = ee3Var2;
            return ee3Var2;
        }
        return ee3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final zk8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            zk8 zk8Var = (zk8) arrayList.get(i);
            if (zk8Var.g()) {
                return zk8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(bm8 bm8Var) {
        sq6 sq6Var = (sq6) this.f;
        if (sq6Var != null) {
            sq6Var.c(bm8Var);
            bm8Var = ((sq6) this.f).i();
        }
        ((pg2) this.c).c(bm8Var);
    }

    public final void d() {
        ((hob) this.e).j();
    }

    public final void f(th0 th0Var) {
        sq6 sq6Var;
        sq6 h2 = th0Var.h();
        if (h2 != null && h2 != (sq6Var = (sq6) this.f)) {
            if (sq6Var == null) {
                this.f = h2;
                this.e = th0Var;
                h2.c((bm8) ((pg2) this.c).e);
                return;
            }
            throw new f84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(zk8 zk8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(zk8Var);
        hob hobVar = (hob) this.e;
        if (zk8Var == hobVar.e) {
            hobVar.e = null;
        }
        if (zk8Var == hobVar.f) {
            al8 al8Var = hobVar.g;
            View view = hobVar.h;
            hobVar.f = null;
            hobVar.g = null;
            hobVar.h = null;
            kob kobVar = hobVar.c;
            if (kobVar != null) {
                kobVar.a(null, null);
            }
            if (al8Var != null) {
                SurfaceTexture surfaceTexture = al8Var.a;
                al8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                zk8Var.a.G(view);
            }
            LaunchActivity launchActivity = hobVar.b;
            if (launchActivity != null && hobVar.i && pl.H1(launchActivity)) {
                hobVar.b.moveTaskToBack(false);
            }
            hobVar.i = false;
            l66 l66Var = hobVar.d;
            if (l66Var != null) {
                l66Var.b(false);
            }
        }
        d();
    }

    public final zk8 h(wk8 wk8Var) {
        zk8 zk8Var = new zk8(this, wk8Var);
        ((ArrayList) this.c).add(zk8Var);
        e("register " + wk8Var);
        d();
        return zk8Var;
    }

    @Override
    public final bm8 i() {
        sq6 sq6Var = (sq6) this.f;
        if (sq6Var != null) {
            return sq6Var.i();
        }
        return (bm8) ((pg2) this.c).e;
    }

    @Override
    public final long j() {
        if (this.a) {
            return ((pg2) this.c).j();
        }
        sq6 sq6Var = (sq6) this.f;
        sq6Var.getClass();
        return sq6Var.j();
    }

    @Override
    public final boolean k() {
        if (this.a) {
            return false;
        }
        sq6 sq6Var = (sq6) this.f;
        sq6Var.getClass();
        return sq6Var.k();
    }

    public ee3(d94 d94Var, eob eobVar) {
        this.d = d94Var;
        ?? obj = new Object();
        obj.d = eobVar;
        obj.e = bm8.d;
        this.c = obj;
        this.a = true;
    }
}
