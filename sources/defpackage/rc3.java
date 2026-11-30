package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class rc3 implements oo6 {
    public static rc3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public rc3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new vkb(this);
    }

    public static rc3 b() {
        rc3 rc3Var = h;
        if (rc3Var == null) {
            rc3 rc3Var2 = new rc3();
            h = rc3Var2;
            return rc3Var2;
        }
        return rc3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final wh8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            wh8 wh8Var = (wh8) arrayList.get(i);
            if (wh8Var.g()) {
                return wh8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(yi8 yi8Var) {
        oo6 oo6Var = (oo6) this.f;
        if (oo6Var != null) {
            oo6Var.c(yi8Var);
            yi8Var = ((oo6) this.f).f();
        }
        ((jf2) this.c).c(yi8Var);
    }

    public final void d() {
        ((vkb) this.e).j();
    }

    @Override
    public final yi8 f() {
        oo6 oo6Var = (oo6) this.f;
        if (oo6Var != null) {
            return oo6Var.f();
        }
        return (yi8) ((jf2) this.c).e;
    }

    @Override
    public final long g() {
        if (this.a) {
            return ((jf2) this.c).g();
        }
        oo6 oo6Var = (oo6) this.f;
        oo6Var.getClass();
        return oo6Var.g();
    }

    @Override
    public final boolean h() {
        if (this.a) {
            return false;
        }
        oo6 oo6Var = (oo6) this.f;
        oo6Var.getClass();
        return oo6Var.h();
    }

    public final void i(vg0 vg0Var) {
        oo6 oo6Var;
        oo6 k = vg0Var.k();
        if (k != null && k != (oo6Var = (oo6) this.f)) {
            if (oo6Var == null) {
                this.f = k;
                this.e = vg0Var;
                k.c((yi8) ((jf2) this.c).e);
                return;
            }
            throw new p64(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(wh8 wh8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(wh8Var);
        vkb vkbVar = (vkb) this.e;
        if (wh8Var == vkbVar.e) {
            vkbVar.e = null;
        }
        if (wh8Var == vkbVar.f) {
            xh8 xh8Var = vkbVar.g;
            View view = vkbVar.h;
            vkbVar.f = null;
            vkbVar.g = null;
            vkbVar.h = null;
            ykb ykbVar = vkbVar.c;
            if (ykbVar != null) {
                ykbVar.a(null, null);
            }
            if (xh8Var != null) {
                SurfaceTexture surfaceTexture = xh8Var.a;
                xh8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                wh8Var.a.K(view);
            }
            LaunchActivity launchActivity = vkbVar.b;
            if (launchActivity != null && vkbVar.i && hl.G1(launchActivity)) {
                vkbVar.b.moveTaskToBack(false);
            }
            vkbVar.i = false;
            j46 j46Var = vkbVar.d;
            if (j46Var != null) {
                j46Var.b(false);
            }
        }
        d();
    }

    public final wh8 k(th8 th8Var) {
        wh8 wh8Var = new wh8(this, th8Var);
        ((ArrayList) this.c).add(wh8Var);
        e("register " + th8Var);
        d();
        return wh8Var;
    }

    public rc3(n74 n74Var, skb skbVar) {
        this.d = n74Var;
        ?? obj = new Object();
        obj.d = skbVar;
        obj.e = yi8.d;
        this.c = obj;
        this.a = true;
    }
}
