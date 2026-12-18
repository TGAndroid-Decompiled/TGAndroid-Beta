package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class vg3 implements xy6 {
    public static vg3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public vg3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new hzb(this);
    }

    public static vg3 c() {
        vg3 vg3Var = h;
        if (vg3Var == null) {
            vg3 vg3Var2 = new vg3();
            h = vg3Var2;
            return vg3Var2;
        }
        return vg3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final zt8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            zt8 zt8Var = (zt8) arrayList.get(i);
            if (zt8Var.g()) {
                return zt8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(bv8 bv8Var) {
        xy6 xy6Var = (xy6) this.f;
        if (xy6Var != null) {
            xy6Var.b(bv8Var);
            bv8Var = ((xy6) this.f).j();
        }
        ((ji2) this.c).b(bv8Var);
    }

    public final void d() {
        ((hzb) this.e).j();
    }

    public final void f(qi0 qi0Var) {
        xy6 xy6Var;
        xy6 h2 = qi0Var.h();
        if (h2 != null && h2 != (xy6Var = (xy6) this.f)) {
            if (xy6Var == null) {
                this.f = h2;
                this.e = qi0Var;
                h2.b((bv8) ((ji2) this.c).e);
                return;
            }
            throw new dc4(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(zt8 zt8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(zt8Var);
        hzb hzbVar = (hzb) this.e;
        if (zt8Var == hzbVar.e) {
            hzbVar.e = null;
        }
        if (zt8Var == hzbVar.f) {
            au8 au8Var = hzbVar.g;
            View view = hzbVar.h;
            hzbVar.f = null;
            hzbVar.g = null;
            hzbVar.h = null;
            kzb kzbVar = hzbVar.c;
            if (kzbVar != null) {
                kzbVar.a(null, null);
            }
            if (au8Var != null) {
                SurfaceTexture surfaceTexture = au8Var.a;
                au8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                zt8Var.a.G(view);
            }
            LaunchActivity launchActivity = hzbVar.b;
            if (launchActivity != null && hzbVar.i && cm.I1(launchActivity)) {
                hzbVar.b.moveTaskToBack(false);
            }
            hzbVar.i = false;
            ae6 ae6Var = hzbVar.d;
            if (ae6Var != null) {
                ae6Var.b(false);
            }
        }
        d();
    }

    public final zt8 h(wt8 wt8Var) {
        zt8 zt8Var = new zt8(this, wt8Var);
        ((ArrayList) this.c).add(zt8Var);
        e("register " + wt8Var);
        d();
        return zt8Var;
    }

    @Override
    public final bv8 j() {
        xy6 xy6Var = (xy6) this.f;
        if (xy6Var != null) {
            return xy6Var.j();
        }
        return (bv8) ((ji2) this.c).e;
    }

    @Override
    public final long p() {
        if (this.a) {
            return ((ji2) this.c).p();
        }
        xy6 xy6Var = (xy6) this.f;
        xy6Var.getClass();
        return xy6Var.p();
    }

    @Override
    public final boolean r() {
        if (this.a) {
            return false;
        }
        xy6 xy6Var = (xy6) this.f;
        xy6Var.getClass();
        return xy6Var.r();
    }

    public vg3(fd4 fd4Var, dzb dzbVar) {
        this.d = fd4Var;
        ?? obj = new Object();
        obj.d = dzbVar;
        obj.e = bv8.d;
        this.c = obj;
        this.a = true;
    }
}
