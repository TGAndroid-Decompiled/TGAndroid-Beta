package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class hh0 {
    public final t25 a;
    public final n35 b;
    public final nm0 c;
    public final nm0 d;
    public final o35 e;
    public final nm0 f;
    public final h25 g;
    public final q35 h;
    public final q35 i;
    public Runnable j;
    public final l35 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public hn5 o;

    public hh0(t25 t25Var, q25 q25Var) {
        this.a = t25Var;
        t25Var.a = new m0(this, (byte) 29);
        n35 n35Var = new n35();
        this.b = n35Var;
        n35Var.a(q25Var.i());
        t25Var.G.add(new r25(n35Var, q25Var));
        if (Build.VERSION.SDK_INT >= 31) {
            h25 h25Var = new h25();
            this.g = h25Var;
            q35 q35Var = new q35(n35Var);
            q35Var.f = n35Var;
            q35Var.h = h25Var.d(2);
            this.h = q35Var;
            q35 q35Var2 = new q35(n35Var);
            this.i = q35Var2;
            q35Var2.f = n35Var;
            q35Var2.h = h25Var.d(3);
            nm0 nm0Var = new nm0(q35Var, q35Var2, n35Var);
            this.c = nm0Var;
            nm0Var.j = t25Var;
            nm0Var.k = true;
            o35 o35Var = new o35(q35Var, q35Var2);
            this.e = o35Var;
            nm0 nm0Var2 = new nm0(q35Var2, q35Var2, n35Var);
            this.f = nm0Var2;
            nm0Var2.j = t25Var;
            nm0 nm0Var3 = new nm0(o35Var, q35Var2, n35Var);
            this.d = nm0Var3;
            nm0Var3.j = t25Var;
            nm0Var3.k = true;
            this.k = h25Var.d(1);
            return;
        }
        this.k = p35.a;
        this.g = null;
        this.h = null;
        this.i = null;
        nm0 nm0Var4 = new nm0(n35Var, n35Var, n35Var);
        this.c = nm0Var4;
        nm0Var4.j = t25Var;
        this.e = null;
        this.d = nm0Var4;
        this.f = nm0Var4;
    }

    public static z25 a(t25 t25Var, l35 l35Var, n35 n35Var, View view) {
        z25 z25Var = new z25(l35Var);
        a35 a35Var = new a35(ul.M(32.0f));
        a35 a35Var2 = new a35(ul.M(56.0f));
        a35 a35Var3 = new a35(ul.M(48.0f));
        if (z25Var.y != 1) {
            z25Var.y = 1;
            z25Var.w = true;
            z25Var.x = true;
            z25Var.invalidateSelf();
        }
        z25Var.H = n35Var;
        z25Var.w = true;
        z25Var.updateColors();
        z25Var.invalidateSelf();
        z25Var.J = (short) 160;
        n35 n35Var2 = z25Var.H;
        if (n35Var2 != null) {
            z25Var.I = svb.r1(0.627451f, n35Var2.b);
        }
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.E = a35Var;
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.F = a35Var2;
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.L = (short) 210;
        n35 n35Var3 = z25Var.H;
        if (n35Var3 != null) {
            z25Var.K = svb.r1(0.8235294f, n35Var3.b);
        }
        z25Var.x = true;
        z25Var.invalidateSelf();
        z25Var.G = a35Var3;
        z25Var.x = true;
        z25Var.invalidateSelf();
        t25Var.c.add(new s25(view, z25Var));
        return z25Var;
    }

    public static z25 c(t25 t25Var, l35 l35Var, n35 n35Var, View view, int i, int i2, int i3) {
        z25 z25Var = new z25(l35Var);
        if (z25Var.y != 4) {
            z25Var.y = 4;
            z25Var.w = true;
            z25Var.x = true;
            z25Var.invalidateSelf();
        }
        z25Var.H = n35Var;
        z25Var.w = true;
        z25Var.updateColors();
        z25Var.invalidateSelf();
        z25Var.J = (short) 160;
        n35 n35Var2 = z25Var.H;
        if (n35Var2 != null) {
            z25Var.I = svb.r1(0.627451f, n35Var2.b);
        }
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.E = new a35(i);
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.F = new a35(i2);
        z25Var.w = true;
        z25Var.invalidateSelf();
        z25Var.L = (short) 210;
        n35 n35Var3 = z25Var.H;
        if (n35Var3 != null) {
            z25Var.K = svb.r1(0.8235294f, n35Var3.b);
        }
        z25Var.x = true;
        z25Var.invalidateSelf();
        z25Var.G = new a35(i3);
        z25Var.x = true;
        z25Var.invalidateSelf();
        t25Var.c.add(new s25(view, z25Var));
        return z25Var;
    }

    public static int g(int i) {
        return Math.max(ul.M(8.0f), ul.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return ul.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - ul.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        ul.x3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final z25 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final z25 d(View view) {
        return c(this.a, this.k, this.b, view, ul.M(28.0f), ul.M(40.0f), ul.M(30.0f));
    }

    public final q35 e() {
        if (t25.f().a) {
            return this.i;
        }
        return null;
    }

    public final q35 f() {
        if (t25.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, ce9 ce9Var, View view, nvb nvbVar) {
        this.m = frameLayout;
        this.n = ce9Var;
        ce9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new gh0(ce9Var, frameLayout, (byte) 1);
        this.a.b(ce9Var);
        ce9Var.setClipToPadding(false);
        l(frameLayout, view, nvbVar);
    }

    public final void k(FrameLayout frameLayout, View view, nvb nvbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, nvbVar);
    }

    public final void l(FrameLayout frameLayout, View view, nvb nvbVar) {
        if (view != null) {
            ul.D2(view);
            frameLayout.addView(view, n0f.e(-1, -2, 48));
            boolean z = view instanceof ata;
            nm0 nm0Var = this.c;
            if (z) {
                ata ataVar = (ata) view;
                ataVar.setExtraHeight(ul.M(6.0f));
                rm0 l = c2e.l(nvbVar);
                ataVar.a0 = nm0Var;
                ataVar.b0 = l;
                ataVar.B();
                ataVar.B0 = this.d;
                ataVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(ul.M(6.0f));
                aVar.U0 = true;
                aVar.T(nm0Var, c2e.l(nvbVar), false);
            }
        }
    }
}
