package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class di0 {
    public final d65 a;
    public final a75 b;
    public final kn0 c;
    public final kn0 d;
    public final kn0 e;
    public final b75 f;
    public final kn0 g;
    public final s55 h;
    public final e75 i;
    public final e75 j;
    public Runnable k;
    public final v65 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public np5 p;

    public di0(d65 d65Var, a65 a65Var) {
        this.a = d65Var;
        d65Var.a = new ag0(this, (byte) 2);
        a75 a75Var = new a75();
        this.b = a75Var;
        a75Var.a(a65Var.k());
        d65Var.G.add(new b65(a75Var, a65Var));
        this.d = new kn0(a75Var, a75Var, a75Var);
        if (Build.VERSION.SDK_INT >= 31) {
            s55 s55Var = new s55();
            this.h = s55Var;
            e75 e75Var = new e75(a75Var);
            e75Var.f = a75Var;
            e75Var.h = s55Var.d(2);
            this.i = e75Var;
            e75 e75Var2 = new e75(a75Var);
            this.j = e75Var2;
            e75Var2.f = a75Var;
            e75Var2.h = s55Var.d(3);
            kn0 kn0Var = new kn0(e75Var, e75Var2, a75Var);
            this.c = kn0Var;
            kn0Var.j = d65Var;
            kn0Var.k = true;
            b75 b75Var = new b75(e75Var, e75Var2);
            this.f = b75Var;
            kn0 kn0Var2 = new kn0(e75Var2, e75Var2, a75Var);
            this.g = kn0Var2;
            kn0Var2.j = d65Var;
            kn0 kn0Var3 = new kn0(b75Var, e75Var2, a75Var);
            this.e = kn0Var3;
            kn0Var3.j = d65Var;
            kn0Var3.k = true;
            this.l = s55Var.d(1);
            return;
        }
        this.l = c75.a;
        this.h = null;
        this.i = null;
        this.j = null;
        kn0 kn0Var4 = new kn0(a75Var, a75Var, a75Var);
        this.c = kn0Var4;
        kn0Var4.j = d65Var;
        this.f = null;
        this.e = kn0Var4;
        this.g = kn0Var4;
    }

    public static j65 a(d65 d65Var, v65 v65Var, a75 a75Var, View view) {
        j65 j65Var = new j65(v65Var);
        k65 k65Var = new k65(nm.M(32.0f));
        k65 k65Var2 = new k65(nm.M(56.0f));
        k65 k65Var3 = new k65(nm.M(48.0f));
        if (j65Var.y != 1) {
            j65Var.y = 1;
            j65Var.w = true;
            j65Var.x = true;
            j65Var.invalidateSelf();
        }
        j65Var.K = a75Var;
        j65Var.w = true;
        j65Var.updateColors();
        j65Var.invalidateSelf();
        j65Var.M = (short) 160;
        a75 a75Var2 = j65Var.K;
        if (a75Var2 != null) {
            j65Var.L = yle.q1(0.627451f, a75Var2.b);
        }
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.H = k65Var;
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.I = k65Var2;
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.O = (short) 210;
        a75 a75Var3 = j65Var.K;
        if (a75Var3 != null) {
            j65Var.N = yle.q1(0.8235294f, a75Var3.b);
        }
        j65Var.x = true;
        j65Var.invalidateSelf();
        j65Var.J = k65Var3;
        j65Var.x = true;
        j65Var.invalidateSelf();
        d65Var.c.add(new c65(view, j65Var));
        return j65Var;
    }

    public static j65 c(d65 d65Var, v65 v65Var, a75 a75Var, View view, int i, int i2, int i3) {
        j65 j65Var = new j65(v65Var);
        if (j65Var.y != 4) {
            j65Var.y = 4;
            j65Var.w = true;
            j65Var.x = true;
            j65Var.invalidateSelf();
        }
        j65Var.K = a75Var;
        j65Var.w = true;
        j65Var.updateColors();
        j65Var.invalidateSelf();
        j65Var.M = (short) 160;
        a75 a75Var2 = j65Var.K;
        if (a75Var2 != null) {
            j65Var.L = yle.q1(0.627451f, a75Var2.b);
        }
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.H = new k65(i);
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.I = new k65(i2);
        j65Var.w = true;
        j65Var.invalidateSelf();
        j65Var.O = (short) 210;
        a75 a75Var3 = j65Var.K;
        if (a75Var3 != null) {
            j65Var.N = yle.q1(0.8235294f, a75Var3.b);
        }
        j65Var.x = true;
        j65Var.invalidateSelf();
        j65Var.J = new k65(i3);
        j65Var.x = true;
        j65Var.invalidateSelf();
        d65Var.c.add(new c65(view, j65Var));
        return j65Var;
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

    public final j65 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final j65 d(View view) {
        return c(this.a, this.l, this.b, view, nm.M(28.0f), nm.M(40.0f), nm.M(30.0f));
    }

    public final e75 e() {
        if (d65.f().a) {
            return this.j;
        }
        return null;
    }

    public final e75 f() {
        if (d65.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, ch9 ch9Var, View view, ule uleVar) {
        this.n = frameLayout;
        this.o = ch9Var;
        ch9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new ci0(ch9Var, frameLayout, (byte) 1);
        this.a.b(ch9Var);
        ch9Var.setClipToPadding(false);
        l(frameLayout, view, uleVar);
    }

    public final void k(FrameLayout frameLayout, View view, ule uleVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, uleVar);
    }

    public final void l(FrameLayout frameLayout, View view, ule uleVar) {
        if (view != null) {
            nm.F2(view);
            frameLayout.addView(view, euh.e(-1, -2, 48));
            boolean z = view instanceof gva;
            kn0 kn0Var = this.c;
            if (z) {
                gva gvaVar = (gva) view;
                gvaVar.setExtraHeight(nm.M(6.0f));
                nn0 m = awg.m(uleVar);
                gvaVar.d0 = kn0Var;
                gvaVar.e0 = m;
                gvaVar.C();
                gvaVar.E0 = this.e;
                gvaVar.F0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(nm.M(6.0f));
                aVar.X0 = true;
                aVar.U(kn0Var, awg.m(uleVar), false);
            }
        }
    }
}
