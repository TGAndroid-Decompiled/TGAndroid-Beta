package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class di0 {
    public final c65 a;
    public final z65 b;
    public final kn0 c;
    public final kn0 d;
    public final kn0 e;
    public final a75 f;
    public final kn0 g;
    public final r55 h;
    public final d75 i;
    public final d75 j;
    public Runnable k;
    public final u65 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public lp5 p;

    public di0(c65 c65Var, z55 z55Var) {
        this.a = c65Var;
        c65Var.a = new ag0(this, (byte) 2);
        z65 z65Var = new z65();
        this.b = z65Var;
        z65Var.a(z55Var.k());
        c65Var.G.add(new a65(z65Var, z55Var));
        this.d = new kn0(z65Var, z65Var, z65Var);
        if (Build.VERSION.SDK_INT >= 31) {
            r55 r55Var = new r55();
            this.h = r55Var;
            d75 d75Var = new d75(z65Var);
            d75Var.f = z65Var;
            d75Var.h = r55Var.d(2);
            this.i = d75Var;
            d75 d75Var2 = new d75(z65Var);
            this.j = d75Var2;
            d75Var2.f = z65Var;
            d75Var2.h = r55Var.d(3);
            kn0 kn0Var = new kn0(d75Var, d75Var2, z65Var);
            this.c = kn0Var;
            kn0Var.j = c65Var;
            kn0Var.k = true;
            a75 a75Var = new a75(d75Var, d75Var2);
            this.f = a75Var;
            kn0 kn0Var2 = new kn0(d75Var2, d75Var2, z65Var);
            this.g = kn0Var2;
            kn0Var2.j = c65Var;
            kn0 kn0Var3 = new kn0(a75Var, d75Var2, z65Var);
            this.e = kn0Var3;
            kn0Var3.j = c65Var;
            kn0Var3.k = true;
            this.l = r55Var.d(1);
            return;
        }
        this.l = b75.a;
        this.h = null;
        this.i = null;
        this.j = null;
        kn0 kn0Var4 = new kn0(z65Var, z65Var, z65Var);
        this.c = kn0Var4;
        kn0Var4.j = c65Var;
        this.f = null;
        this.e = kn0Var4;
        this.g = kn0Var4;
    }

    public static i65 a(c65 c65Var, u65 u65Var, z65 z65Var, View view) {
        i65 i65Var = new i65(u65Var);
        j65 j65Var = new j65(nm.M(32.0f));
        j65 j65Var2 = new j65(nm.M(56.0f));
        j65 j65Var3 = new j65(nm.M(48.0f));
        if (i65Var.y != 1) {
            i65Var.y = 1;
            i65Var.w = true;
            i65Var.x = true;
            i65Var.invalidateSelf();
        }
        i65Var.K = z65Var;
        i65Var.w = true;
        i65Var.updateColors();
        i65Var.invalidateSelf();
        i65Var.M = (short) 160;
        z65 z65Var2 = i65Var.K;
        if (z65Var2 != null) {
            i65Var.L = aje.q1(0.627451f, z65Var2.b);
        }
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.H = j65Var;
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.I = j65Var2;
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.O = (short) 210;
        z65 z65Var3 = i65Var.K;
        if (z65Var3 != null) {
            i65Var.N = aje.q1(0.8235294f, z65Var3.b);
        }
        i65Var.x = true;
        i65Var.invalidateSelf();
        i65Var.J = j65Var3;
        i65Var.x = true;
        i65Var.invalidateSelf();
        c65Var.c.add(new b65(view, i65Var));
        return i65Var;
    }

    public static i65 c(c65 c65Var, u65 u65Var, z65 z65Var, View view, int i, int i2, int i3) {
        i65 i65Var = new i65(u65Var);
        if (i65Var.y != 4) {
            i65Var.y = 4;
            i65Var.w = true;
            i65Var.x = true;
            i65Var.invalidateSelf();
        }
        i65Var.K = z65Var;
        i65Var.w = true;
        i65Var.updateColors();
        i65Var.invalidateSelf();
        i65Var.M = (short) 160;
        z65 z65Var2 = i65Var.K;
        if (z65Var2 != null) {
            i65Var.L = aje.q1(0.627451f, z65Var2.b);
        }
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.H = new j65(i);
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.I = new j65(i2);
        i65Var.w = true;
        i65Var.invalidateSelf();
        i65Var.O = (short) 210;
        z65 z65Var3 = i65Var.K;
        if (z65Var3 != null) {
            i65Var.N = aje.q1(0.8235294f, z65Var3.b);
        }
        i65Var.x = true;
        i65Var.invalidateSelf();
        i65Var.J = new j65(i3);
        i65Var.x = true;
        i65Var.invalidateSelf();
        c65Var.c.add(new b65(view, i65Var));
        return i65Var;
    }

    public static int g(int i) {
        return Math.max(nm.M(8.0f), nm.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return nm.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - nm.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        nm.A3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final i65 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final i65 d(View view) {
        return c(this.a, this.l, this.b, view, nm.M(28.0f), nm.M(40.0f), nm.M(30.0f));
    }

    public final d75 e() {
        if (c65.f().a) {
            return this.j;
        }
        return null;
    }

    public final d75 f() {
        if (c65.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, kf9 kf9Var, View view, wie wieVar) {
        this.n = frameLayout;
        this.o = kf9Var;
        kf9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new ci0(kf9Var, frameLayout, (byte) 1);
        this.a.b(kf9Var);
        kf9Var.setClipToPadding(false);
        l(frameLayout, view, wieVar);
    }

    public final void k(FrameLayout frameLayout, View view, wie wieVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, wieVar);
    }

    public final void l(FrameLayout frameLayout, View view, wie wieVar) {
        if (view != null) {
            nm.F2(view);
            frameLayout.addView(view, nqh.e(-1, -2, 48));
            boolean z = view instanceof mta;
            kn0 kn0Var = this.c;
            if (z) {
                mta mtaVar = (mta) view;
                mtaVar.setExtraHeight(nm.M(6.0f));
                nn0 m = ksg.m(wieVar);
                mtaVar.d0 = kn0Var;
                mtaVar.e0 = m;
                mtaVar.C();
                mtaVar.E0 = this.e;
                mtaVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(nm.M(6.0f));
                aVar.X0 = true;
                aVar.U(kn0Var, ksg.m(wieVar), false);
            }
        }
    }
}
