package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class ee3 implements gq6 {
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
        this.e = new umb(this);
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
        gq6 gq6Var = (gq6) this.f;
        if (gq6Var != null) {
            gq6Var.c(uk8Var);
            uk8Var = ((gq6) this.f).i();
        }
        ((pg2) this.c).c(uk8Var);
    }

    public final void d() {
        ((umb) this.e).j();
    }

    public final void f(sh0 sh0Var) {
        gq6 gq6Var;
        gq6 h2 = sh0Var.h();
        if (h2 != null && h2 != (gq6Var = (gq6) this.f)) {
            if (gq6Var == null) {
                this.f = h2;
                this.e = sh0Var;
                h2.c((uk8) ((pg2) this.c).e);
                return;
            }
            throw new f84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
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
            if (launchActivity != null && umbVar.i && ol.G1(launchActivity)) {
                umbVar.b.moveTaskToBack(false);
            }
            umbVar.i = false;
            b66 b66Var = umbVar.d;
            if (b66Var != null) {
                b66Var.b(false);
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
        gq6 gq6Var = (gq6) this.f;
        if (gq6Var != null) {
            return gq6Var.i();
        }
        return (uk8) ((pg2) this.c).e;
    }

    @Override
    public final long j() {
        if (this.a) {
            return ((pg2) this.c).j();
        }
        gq6 gq6Var = (gq6) this.f;
        gq6Var.getClass();
        return gq6Var.j();
    }

    @Override
    public final boolean k() {
        if (this.a) {
            return false;
        }
        gq6 gq6Var = (gq6) this.f;
        gq6Var.getClass();
        return gq6Var.k();
    }

    public ee3(d94 d94Var, rmb rmbVar) {
        this.d = d94Var;
        ?? obj = new Object();
        obj.d = rmbVar;
        obj.e = uk8.d;
        this.c = obj;
        this.a = true;
    }
}
