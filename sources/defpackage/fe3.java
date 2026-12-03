package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class fe3 implements hq6 {
    public static fe3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public fe3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new umb(this);
    }

    public static fe3 b() {
        fe3 fe3Var = h;
        if (fe3Var == null) {
            fe3 fe3Var2 = new fe3();
            h = fe3Var2;
            return fe3Var2;
        }
        return fe3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final sj8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            sj8 sj8Var = (sj8) arrayList.get(i);
            if (sj8Var.g()) {
                return sj8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(uk8 uk8Var) {
        hq6 hq6Var = (hq6) this.f;
        if (hq6Var != null) {
            hq6Var.c(uk8Var);
            uk8Var = ((hq6) this.f).i();
        }
        ((qg2) this.c).c(uk8Var);
    }

    public final void d() {
        ((umb) this.e).j();
    }

    public final void f(th0 th0Var) {
        hq6 hq6Var;
        hq6 h2 = th0Var.h();
        if (h2 != null && h2 != (hq6Var = (hq6) this.f)) {
            if (hq6Var == null) {
                this.f = h2;
                this.e = th0Var;
                h2.c((uk8) ((qg2) this.c).e);
                return;
            }
            throw new g84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(sj8 sj8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(sj8Var);
        umb umbVar = (umb) this.e;
        if (sj8Var == umbVar.e) {
            umbVar.e = null;
        }
        if (sj8Var == umbVar.f) {
            tj8 tj8Var = umbVar.g;
            View view = umbVar.h;
            umbVar.f = null;
            umbVar.g = null;
            umbVar.h = null;
            xmb xmbVar = umbVar.c;
            if (xmbVar != null) {
                xmbVar.a(null, null);
            }
            if (tj8Var != null) {
                SurfaceTexture surfaceTexture = tj8Var.a;
                tj8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                sj8Var.a.H(view);
            }
            LaunchActivity launchActivity = umbVar.b;
            if (launchActivity != null && umbVar.i && pl.H1(launchActivity)) {
                umbVar.b.moveTaskToBack(false);
            }
            umbVar.i = false;
            c66 c66Var = umbVar.d;
            if (c66Var != null) {
                c66Var.b(false);
            }
        }
        d();
    }

    public final sj8 h(oj8 oj8Var) {
        sj8 sj8Var = new sj8(this, oj8Var);
        ((ArrayList) this.c).add(sj8Var);
        e("register " + oj8Var);
        d();
        return sj8Var;
    }

    @Override
    public final uk8 i() {
        hq6 hq6Var = (hq6) this.f;
        if (hq6Var != null) {
            return hq6Var.i();
        }
        return (uk8) ((qg2) this.c).e;
    }

    @Override
    public final long j() {
        if (this.a) {
            return ((qg2) this.c).j();
        }
        hq6 hq6Var = (hq6) this.f;
        hq6Var.getClass();
        return hq6Var.j();
    }

    @Override
    public final boolean k() {
        if (this.a) {
            return false;
        }
        hq6 hq6Var = (hq6) this.f;
        hq6Var.getClass();
        return hq6Var.k();
    }

    public fe3(e94 e94Var, rmb rmbVar) {
        this.d = e94Var;
        ?? obj = new Object();
        obj.d = rmbVar;
        obj.e = uk8.d;
        this.c = obj;
        this.a = true;
    }
}
