package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class eg0 {
    public final n05 a;
    public final g15 b;
    public final ll0 c;
    public final ll0 d;
    public final h15 e;
    public final ll0 f;
    public final b05 g;
    public final j15 h;
    public final j15 i;
    public Runnable j;
    public final e15 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public bl5 o;

    public eg0(n05 n05Var, k05 k05Var) {
        this.a = n05Var;
        n05Var.a = new m0(this, (byte) 29);
        n05Var.d = new y05(hl.M(48.0f));
        g15 g15Var = new g15();
        this.b = g15Var;
        g15Var.a(k05Var.g());
        n05Var.E.add(new l05(g15Var, k05Var));
        if (Build.VERSION.SDK_INT >= 31) {
            b05 b05Var = new b05();
            this.g = b05Var;
            j15 j15Var = new j15(g15Var);
            j15Var.f = g15Var;
            j15Var.h = b05Var.d(2);
            this.h = j15Var;
            j15 j15Var2 = new j15(g15Var);
            this.i = j15Var2;
            j15Var2.f = g15Var;
            j15Var2.h = b05Var.d(3);
            ll0 ll0Var = new ll0(j15Var, j15Var2, g15Var);
            this.c = ll0Var;
            ll0Var.j = n05Var;
            ll0Var.k = true;
            h15 h15Var = new h15(j15Var, j15Var2);
            this.e = h15Var;
            ll0 ll0Var2 = new ll0(j15Var2, j15Var2, g15Var);
            this.f = ll0Var2;
            ll0Var2.j = n05Var;
            ll0 ll0Var3 = new ll0(h15Var, j15Var2, g15Var);
            this.d = ll0Var3;
            ll0Var3.j = n05Var;
            ll0Var3.k = true;
            this.k = b05Var.d(1);
            return;
        }
        this.k = i15.a;
        this.g = null;
        this.h = null;
        this.i = null;
        ll0 ll0Var4 = new ll0(g15Var, g15Var, g15Var);
        this.c = ll0Var4;
        ll0Var4.j = n05Var;
        this.e = null;
        this.d = ll0Var4;
        this.f = ll0Var4;
    }

    public static int e(int i) {
        return Math.max(hl.M(8.0f), hl.M(48.0f) - i);
    }

    public static int f(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return hl.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - hl.M(46.0f)) / 2));
    }

    public static void g(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -e(i);
        int i6 = -e(i2);
        hl.w3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final t05 a(View view) {
        t05 t05Var = new t05(this.k);
        u05 u05Var = new u05(hl.M(32.0f));
        u05 u05Var2 = new u05(hl.M(56.0f));
        u05 u05Var3 = new u05(hl.M(48.0f));
        if (t05Var.y != 1) {
            t05Var.y = 1;
            t05Var.w = true;
            t05Var.x = true;
            t05Var.invalidateSelf();
        }
        t05Var.H = this.b;
        t05Var.w = true;
        t05Var.updateColors();
        t05Var.invalidateSelf();
        t05Var.J = (short) 160;
        g15 g15Var = t05Var.H;
        if (g15Var != null) {
            t05Var.I = xrb.p1(0.627451f, g15Var.b);
        }
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.E = u05Var;
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.F = u05Var2;
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.L = (short) 210;
        g15 g15Var2 = t05Var.H;
        if (g15Var2 != null) {
            t05Var.K = xrb.p1(0.8235294f, g15Var2.b);
        }
        t05Var.x = true;
        t05Var.invalidateSelf();
        t05Var.G = u05Var3;
        t05Var.x = true;
        t05Var.invalidateSelf();
        this.a.c.add(new m05(view, t05Var));
        return t05Var;
    }

    public final t05 b(View view) {
        t05 t05Var = new t05(this.k);
        u05 u05Var = new u05(hl.M(28.0f));
        u05 u05Var2 = new u05(hl.M(40.0f));
        u05 u05Var3 = new u05(hl.M(30.0f));
        if (t05Var.y != 4) {
            t05Var.y = 4;
            t05Var.w = true;
            t05Var.x = true;
            t05Var.invalidateSelf();
        }
        t05Var.H = this.b;
        t05Var.w = true;
        t05Var.updateColors();
        t05Var.invalidateSelf();
        t05Var.J = (short) 160;
        g15 g15Var = t05Var.H;
        if (g15Var != null) {
            t05Var.I = xrb.p1(0.627451f, g15Var.b);
        }
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.E = u05Var;
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.F = u05Var2;
        t05Var.w = true;
        t05Var.invalidateSelf();
        t05Var.L = (short) 210;
        g15 g15Var2 = t05Var.H;
        if (g15Var2 != null) {
            t05Var.K = xrb.p1(0.8235294f, g15Var2.b);
        }
        t05Var.x = true;
        t05Var.invalidateSelf();
        t05Var.G = u05Var3;
        t05Var.x = true;
        t05Var.invalidateSelf();
        this.a.c.add(new m05(view, t05Var));
        return t05Var;
    }

    public final j15 c() {
        if (n05.f().a) {
            return this.i;
        }
        return null;
    }

    public final j15 d() {
        if (n05.f().a) {
            return this.h;
        }
        return null;
    }

    public final void h(FrameLayout frameLayout, ra9 ra9Var, View view, trb trbVar) {
        this.m = frameLayout;
        this.n = ra9Var;
        ra9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new dg0(ra9Var, frameLayout, (byte) 1);
        this.a.b(ra9Var);
        ra9Var.setClipToPadding(false);
        j(frameLayout, view, trbVar);
    }

    public final void i(FrameLayout frameLayout, View view, trb trbVar) {
        this.m = frameLayout;
        this.n = null;
        j(frameLayout, view, trbVar);
    }

    public final void j(FrameLayout frameLayout, View view, trb trbVar) {
        if (view != null) {
            hl.C2(view);
            frameLayout.addView(view, rwe.e(-1, -2, 48));
            boolean z = view instanceof cpa;
            ll0 ll0Var = this.c;
            if (z) {
                cpa cpaVar = (cpa) view;
                cpaVar.setExtraHeight(hl.M(6.0f));
                ol0 l = cyd.l(trbVar);
                cpaVar.S = ll0Var;
                cpaVar.T = l;
                cpaVar.s();
                cpaVar.v0 = this.d;
                cpaVar.w0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(hl.M(6.0f));
                aVar.U0 = true;
                aVar.P(ll0Var, cyd.l(trbVar), false);
            }
        }
    }
}
