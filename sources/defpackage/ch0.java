package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ch0 {
    public final e25 a;
    public final y25 b;
    public final im0 c;
    public final im0 d;
    public final z25 e;
    public final im0 f;
    public final s15 g;
    public final b35 h;
    public final b35 i;
    public Runnable j;
    public final w25 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public tm5 o;

    public ch0(e25 e25Var, b25 b25Var) {
        this.a = e25Var;
        e25Var.a = new ah0(this, (byte) 0);
        y25 y25Var = new y25();
        this.b = y25Var;
        y25Var.a(b25Var.g());
        e25Var.G.add(new c25(y25Var, b25Var));
        if (Build.VERSION.SDK_INT >= 31) {
            s15 s15Var = new s15();
            this.g = s15Var;
            b35 b35Var = new b35(y25Var);
            b35Var.f = y25Var;
            b35Var.h = s15Var.d(2);
            this.h = b35Var;
            b35 b35Var2 = new b35(y25Var);
            this.i = b35Var2;
            b35Var2.f = y25Var;
            b35Var2.h = s15Var.d(3);
            im0 im0Var = new im0(b35Var, b35Var2, y25Var);
            this.c = im0Var;
            im0Var.j = e25Var;
            im0Var.k = true;
            z25 z25Var = new z25(b35Var, b35Var2);
            this.e = z25Var;
            im0 im0Var2 = new im0(b35Var2, b35Var2, y25Var);
            this.f = im0Var2;
            im0Var2.j = e25Var;
            im0 im0Var3 = new im0(z25Var, b35Var2, y25Var);
            this.d = im0Var3;
            im0Var3.j = e25Var;
            im0Var3.k = true;
            this.k = s15Var.d(1);
            return;
        }
        this.k = a35.a;
        this.g = null;
        this.h = null;
        this.i = null;
        im0 im0Var4 = new im0(y25Var, y25Var, y25Var);
        this.c = im0Var4;
        im0Var4.j = e25Var;
        this.e = null;
        this.d = im0Var4;
        this.f = im0Var4;
    }

    public static k25 a(e25 e25Var, w25 w25Var, y25 y25Var, View view) {
        k25 k25Var = new k25(w25Var);
        l25 l25Var = new l25(ol.M(32.0f));
        l25 l25Var2 = new l25(ol.M(56.0f));
        l25 l25Var3 = new l25(ol.M(48.0f));
        if (k25Var.y != 1) {
            k25Var.y = 1;
            k25Var.w = true;
            k25Var.x = true;
            k25Var.invalidateSelf();
        }
        k25Var.H = y25Var;
        k25Var.w = true;
        k25Var.updateColors();
        k25Var.invalidateSelf();
        k25Var.J = (short) 160;
        y25 y25Var2 = k25Var.H;
        if (y25Var2 != null) {
            k25Var.I = xtb.p1(0.627451f, y25Var2.b);
        }
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.E = l25Var;
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.F = l25Var2;
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.L = (short) 210;
        y25 y25Var3 = k25Var.H;
        if (y25Var3 != null) {
            k25Var.K = xtb.p1(0.8235294f, y25Var3.b);
        }
        k25Var.x = true;
        k25Var.invalidateSelf();
        k25Var.G = l25Var3;
        k25Var.x = true;
        k25Var.invalidateSelf();
        e25Var.c.add(new d25(view, k25Var));
        return k25Var;
    }

    public static k25 c(e25 e25Var, w25 w25Var, y25 y25Var, View view, int i, int i2, int i3) {
        k25 k25Var = new k25(w25Var);
        if (k25Var.y != 4) {
            k25Var.y = 4;
            k25Var.w = true;
            k25Var.x = true;
            k25Var.invalidateSelf();
        }
        k25Var.H = y25Var;
        k25Var.w = true;
        k25Var.updateColors();
        k25Var.invalidateSelf();
        k25Var.J = (short) 160;
        y25 y25Var2 = k25Var.H;
        if (y25Var2 != null) {
            k25Var.I = xtb.p1(0.627451f, y25Var2.b);
        }
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.E = new l25(i);
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.F = new l25(i2);
        k25Var.w = true;
        k25Var.invalidateSelf();
        k25Var.L = (short) 210;
        y25 y25Var3 = k25Var.H;
        if (y25Var3 != null) {
            k25Var.K = xtb.p1(0.8235294f, y25Var3.b);
        }
        k25Var.x = true;
        k25Var.invalidateSelf();
        k25Var.G = new l25(i3);
        k25Var.x = true;
        k25Var.invalidateSelf();
        e25Var.c.add(new d25(view, k25Var));
        return k25Var;
    }

    public static int g(int i) {
        return Math.max(ol.M(8.0f), ol.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return ol.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - ol.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        ol.w3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final k25 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final k25 d(View view) {
        return c(this.a, this.k, this.b, view, ol.M(28.0f), ol.M(40.0f), ol.M(30.0f));
    }

    public final b35 e() {
        if (e25.f().a) {
            return this.i;
        }
        return null;
    }

    public final b35 f() {
        if (e25.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, mc9 mc9Var, View view, stb stbVar) {
        this.m = frameLayout;
        this.n = mc9Var;
        mc9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new bh0(mc9Var, frameLayout, (byte) 1);
        this.a.b(mc9Var);
        mc9Var.setClipToPadding(false);
        l(frameLayout, view, stbVar);
    }

    public final void k(FrameLayout frameLayout, View view, stb stbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, stbVar);
    }

    public final void l(FrameLayout frameLayout, View view, stb stbVar) {
        if (view != null) {
            ol.C2(view);
            frameLayout.addView(view, tye.e(-1, -2, 48));
            boolean z = view instanceof bra;
            im0 im0Var = this.c;
            if (z) {
                bra braVar = (bra) view;
                braVar.setExtraHeight(ol.M(6.0f));
                lm0 l = i0e.l(stbVar);
                braVar.a0 = im0Var;
                braVar.b0 = l;
                braVar.A();
                braVar.B0 = this.d;
                braVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(ol.M(6.0f));
                aVar.U0 = true;
                aVar.T(im0Var, i0e.l(stbVar), false);
            }
        }
    }
}
