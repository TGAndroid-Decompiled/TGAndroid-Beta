package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class dh0 {
    public final f25 a;
    public final z25 b;
    public final jm0 c;
    public final jm0 d;
    public final a35 e;
    public final jm0 f;
    public final t15 g;
    public final c35 h;
    public final c35 i;
    public Runnable j;
    public final x25 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public um5 o;

    public dh0(f25 f25Var, c25 c25Var) {
        this.a = f25Var;
        f25Var.a = new bh0(this, (byte) 0);
        z25 z25Var = new z25();
        this.b = z25Var;
        z25Var.a(c25Var.g());
        f25Var.G.add(new d25(z25Var, c25Var));
        if (Build.VERSION.SDK_INT >= 31) {
            t15 t15Var = new t15();
            this.g = t15Var;
            c35 c35Var = new c35(z25Var);
            c35Var.f = z25Var;
            c35Var.h = t15Var.d(2);
            this.h = c35Var;
            c35 c35Var2 = new c35(z25Var);
            this.i = c35Var2;
            c35Var2.f = z25Var;
            c35Var2.h = t15Var.d(3);
            jm0 jm0Var = new jm0(c35Var, c35Var2, z25Var);
            this.c = jm0Var;
            jm0Var.j = f25Var;
            jm0Var.k = true;
            a35 a35Var = new a35(c35Var, c35Var2);
            this.e = a35Var;
            jm0 jm0Var2 = new jm0(c35Var2, c35Var2, z25Var);
            this.f = jm0Var2;
            jm0Var2.j = f25Var;
            jm0 jm0Var3 = new jm0(a35Var, c35Var2, z25Var);
            this.d = jm0Var3;
            jm0Var3.j = f25Var;
            jm0Var3.k = true;
            this.k = t15Var.d(1);
            return;
        }
        this.k = b35.a;
        this.g = null;
        this.h = null;
        this.i = null;
        jm0 jm0Var4 = new jm0(z25Var, z25Var, z25Var);
        this.c = jm0Var4;
        jm0Var4.j = f25Var;
        this.e = null;
        this.d = jm0Var4;
        this.f = jm0Var4;
    }

    public static l25 a(f25 f25Var, x25 x25Var, z25 z25Var, View view) {
        l25 l25Var = new l25(x25Var);
        m25 m25Var = new m25(pl.M(32.0f));
        m25 m25Var2 = new m25(pl.M(56.0f));
        m25 m25Var3 = new m25(pl.M(48.0f));
        if (l25Var.y != 1) {
            l25Var.y = 1;
            l25Var.w = true;
            l25Var.x = true;
            l25Var.invalidateSelf();
        }
        l25Var.H = z25Var;
        l25Var.w = true;
        l25Var.updateColors();
        l25Var.invalidateSelf();
        l25Var.J = (short) 160;
        z25 z25Var2 = l25Var.H;
        if (z25Var2 != null) {
            l25Var.I = wtb.p1(0.627451f, z25Var2.b);
        }
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.E = m25Var;
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.F = m25Var2;
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.L = (short) 210;
        z25 z25Var3 = l25Var.H;
        if (z25Var3 != null) {
            l25Var.K = wtb.p1(0.8235294f, z25Var3.b);
        }
        l25Var.x = true;
        l25Var.invalidateSelf();
        l25Var.G = m25Var3;
        l25Var.x = true;
        l25Var.invalidateSelf();
        f25Var.c.add(new e25(view, l25Var));
        return l25Var;
    }

    public static l25 c(f25 f25Var, x25 x25Var, z25 z25Var, View view, int i, int i2, int i3) {
        l25 l25Var = new l25(x25Var);
        if (l25Var.y != 4) {
            l25Var.y = 4;
            l25Var.w = true;
            l25Var.x = true;
            l25Var.invalidateSelf();
        }
        l25Var.H = z25Var;
        l25Var.w = true;
        l25Var.updateColors();
        l25Var.invalidateSelf();
        l25Var.J = (short) 160;
        z25 z25Var2 = l25Var.H;
        if (z25Var2 != null) {
            l25Var.I = wtb.p1(0.627451f, z25Var2.b);
        }
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.E = new m25(i);
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.F = new m25(i2);
        l25Var.w = true;
        l25Var.invalidateSelf();
        l25Var.L = (short) 210;
        z25 z25Var3 = l25Var.H;
        if (z25Var3 != null) {
            l25Var.K = wtb.p1(0.8235294f, z25Var3.b);
        }
        l25Var.x = true;
        l25Var.invalidateSelf();
        l25Var.G = new m25(i3);
        l25Var.x = true;
        l25Var.invalidateSelf();
        f25Var.c.add(new e25(view, l25Var));
        return l25Var;
    }

    public static int g(int i) {
        return Math.max(pl.M(8.0f), pl.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return pl.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - pl.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        pl.x3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final l25 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final l25 d(View view) {
        return c(this.a, this.k, this.b, view, pl.M(28.0f), pl.M(40.0f), pl.M(30.0f));
    }

    public final c35 e() {
        if (f25.f().a) {
            return this.i;
        }
        return null;
    }

    public final c35 f() {
        if (f25.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, mc9 mc9Var, View view, stb stbVar) {
        this.m = frameLayout;
        this.n = mc9Var;
        mc9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new ch0(mc9Var, frameLayout, (byte) 1);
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
            pl.D2(view);
            frameLayout.addView(view, sye.e(-1, -2, 48));
            boolean z = view instanceof bra;
            jm0 jm0Var = this.c;
            if (z) {
                bra braVar = (bra) view;
                braVar.setExtraHeight(pl.M(6.0f));
                mm0 l = h0e.l(stbVar);
                braVar.a0 = jm0Var;
                braVar.b0 = l;
                braVar.A();
                braVar.B0 = this.d;
                braVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(pl.M(6.0f));
                aVar.U0 = true;
                aVar.T(jm0Var, h0e.l(stbVar), false);
            }
        }
    }
}
