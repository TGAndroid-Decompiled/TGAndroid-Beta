package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class nd3 implements fo6 {
    public static nd3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public nd3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new yjb(this);
    }

    public static nd3 b() {
        nd3 nd3Var = h;
        if (nd3Var == null) {
            nd3 nd3Var2 = new nd3();
            h = nd3Var2;
            return nd3Var2;
        }
        return nd3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final xg8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            xg8 xg8Var = (xg8) arrayList.get(i);
            if (xg8Var.g()) {
                return xg8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(zh8 zh8Var) {
        fo6 fo6Var = (fo6) this.f;
        if (fo6Var != null) {
            fo6Var.c(zh8Var);
            zh8Var = ((fo6) this.f).f();
        }
        ((fg2) this.c).c(zh8Var);
    }

    public final void d() {
        ((yjb) this.e).j();
    }

    @Override
    public final zh8 f() {
        fo6 fo6Var = (fo6) this.f;
        if (fo6Var != null) {
            return fo6Var.f();
        }
        return (zh8) ((fg2) this.c).e;
    }

    @Override
    public final long g() {
        if (this.a) {
            return ((fg2) this.c).g();
        }
        fo6 fo6Var = (fo6) this.f;
        fo6Var.getClass();
        return fo6Var.g();
    }

    @Override
    public final boolean h() {
        if (this.a) {
            return false;
        }
        fo6 fo6Var = (fo6) this.f;
        fo6Var.getClass();
        return fo6Var.h();
    }

    public final void i(vh0 vh0Var) {
        fo6 fo6Var;
        fo6 k = vh0Var.k();
        if (k != null && k != (fo6Var = (fo6) this.f)) {
            if (fo6Var == null) {
                this.f = k;
                this.e = vh0Var;
                k.c((zh8) ((fg2) this.c).e);
                return;
            }
            throw new i74(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(xg8 xg8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(xg8Var);
        yjb yjbVar = (yjb) this.e;
        if (xg8Var == yjbVar.e) {
            yjbVar.e = null;
        }
        if (xg8Var == yjbVar.f) {
            yg8 yg8Var = yjbVar.g;
            View view = yjbVar.h;
            yjbVar.f = null;
            yjbVar.g = null;
            yjbVar.h = null;
            bkb bkbVar = yjbVar.c;
            if (bkbVar != null) {
                bkbVar.a(null, null);
            }
            if (yg8Var != null) {
                SurfaceTexture surfaceTexture = yg8Var.a;
                yg8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                xg8Var.a.K(view);
            }
            LaunchActivity launchActivity = yjbVar.b;
            if (launchActivity != null && yjbVar.i && hm.F1(launchActivity)) {
                yjbVar.b.moveTaskToBack(false);
            }
            yjbVar.i = false;
            b46 b46Var = yjbVar.d;
            if (b46Var != null) {
                b46Var.b(false);
            }
        }
        d();
    }

    public final xg8 k(ug8 ug8Var) {
        xg8 xg8Var = new xg8(this, ug8Var);
        ((ArrayList) this.c).add(xg8Var);
        e("register " + ug8Var);
        d();
        return xg8Var;
    }

    public nd3(f84 f84Var, vjb vjbVar) {
        this.d = f84Var;
        ?? obj = new Object();
        obj.d = vjbVar;
        obj.e = zh8.d;
        this.c = obj;
        this.a = true;
    }
}
