package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class ch0 {
    public final d25 a;
    public final x25 b;
    public final im0 c;
    public final im0 d;
    public final y25 e;
    public final im0 f;
    public final r15 g;
    public final a35 h;
    public final a35 i;
    public Runnable j;
    public final v25 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public sm5 o;

    public ch0(d25 d25Var, a25 a25Var) {
        this.a = d25Var;
        d25Var.a = new ah0(this, (byte) 0);
        x25 x25Var = new x25();
        this.b = x25Var;
        x25Var.a(a25Var.g());
        d25Var.G.add(new b25(x25Var, a25Var));
        if (Build.VERSION.SDK_INT >= 31) {
            r15 r15Var = new r15();
            this.g = r15Var;
            a35 a35Var = new a35(x25Var);
            a35Var.f = x25Var;
            a35Var.h = r15Var.d(2);
            this.h = a35Var;
            a35 a35Var2 = new a35(x25Var);
            this.i = a35Var2;
            a35Var2.f = x25Var;
            a35Var2.h = r15Var.d(3);
            im0 im0Var = new im0(a35Var, a35Var2, x25Var);
            this.c = im0Var;
            im0Var.j = d25Var;
            im0Var.k = true;
            y25 y25Var = new y25(a35Var, a35Var2);
            this.e = y25Var;
            im0 im0Var2 = new im0(a35Var2, a35Var2, x25Var);
            this.f = im0Var2;
            im0Var2.j = d25Var;
            im0 im0Var3 = new im0(y25Var, a35Var2, x25Var);
            this.d = im0Var3;
            im0Var3.j = d25Var;
            im0Var3.k = true;
            this.k = r15Var.d(1);
            return;
        }
        this.k = z25.a;
        this.g = null;
        this.h = null;
        this.i = null;
        im0 im0Var4 = new im0(x25Var, x25Var, x25Var);
        this.c = im0Var4;
        im0Var4.j = d25Var;
        this.e = null;
        this.d = im0Var4;
        this.f = im0Var4;
    }

    public static j25 a(d25 d25Var, v25 v25Var, x25 x25Var, View view) {
        j25 j25Var = new j25(v25Var);
        k25 k25Var = new k25(ol.M(32.0f));
        k25 k25Var2 = new k25(ol.M(56.0f));
        k25 k25Var3 = new k25(ol.M(48.0f));
        if (j25Var.y != 1) {
            j25Var.y = 1;
            j25Var.w = true;
            j25Var.x = true;
            j25Var.invalidateSelf();
        }
        j25Var.H = x25Var;
        j25Var.w = true;
        j25Var.updateColors();
        j25Var.invalidateSelf();
        j25Var.J = (short) 160;
        x25 x25Var2 = j25Var.H;
        if (x25Var2 != null) {
            j25Var.I = wtb.p1(0.627451f, x25Var2.b);
        }
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.E = k25Var;
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.F = k25Var2;
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.L = (short) 210;
        x25 x25Var3 = j25Var.H;
        if (x25Var3 != null) {
            j25Var.K = wtb.p1(0.8235294f, x25Var3.b);
        }
        j25Var.x = true;
        j25Var.invalidateSelf();
        j25Var.G = k25Var3;
        j25Var.x = true;
        j25Var.invalidateSelf();
        d25Var.c.add(new c25(view, j25Var));
        return j25Var;
    }

    public static j25 c(d25 d25Var, v25 v25Var, x25 x25Var, View view, int i, int i2, int i3) {
        j25 j25Var = new j25(v25Var);
        if (j25Var.y != 4) {
            j25Var.y = 4;
            j25Var.w = true;
            j25Var.x = true;
            j25Var.invalidateSelf();
        }
        j25Var.H = x25Var;
        j25Var.w = true;
        j25Var.updateColors();
        j25Var.invalidateSelf();
        j25Var.J = (short) 160;
        x25 x25Var2 = j25Var.H;
        if (x25Var2 != null) {
            j25Var.I = wtb.p1(0.627451f, x25Var2.b);
        }
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.E = new k25(i);
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.F = new k25(i2);
        j25Var.w = true;
        j25Var.invalidateSelf();
        j25Var.L = (short) 210;
        x25 x25Var3 = j25Var.H;
        if (x25Var3 != null) {
            j25Var.K = wtb.p1(0.8235294f, x25Var3.b);
        }
        j25Var.x = true;
        j25Var.invalidateSelf();
        j25Var.G = new k25(i3);
        j25Var.x = true;
        j25Var.invalidateSelf();
        d25Var.c.add(new c25(view, j25Var));
        return j25Var;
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

    public final j25 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final j25 d(View view) {
        return c(this.a, this.k, this.b, view, ol.M(28.0f), ol.M(40.0f), ol.M(30.0f));
    }

    public final a35 e() {
        if (d25.f().a) {
            return this.i;
        }
        return null;
    }

    public final a35 f() {
        if (d25.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, lc9 lc9Var, View view, rtb rtbVar) {
        this.m = frameLayout;
        this.n = lc9Var;
        lc9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new bh0(lc9Var, frameLayout, (byte) 1);
        this.a.b(lc9Var);
        lc9Var.setClipToPadding(false);
        l(frameLayout, view, rtbVar);
    }

    public final void k(FrameLayout frameLayout, View view, rtb rtbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, rtbVar);
    }

    public final void l(FrameLayout frameLayout, View view, rtb rtbVar) {
        if (view != null) {
            ol.C2(view);
            frameLayout.addView(view, sye.e(-1, -2, 48));
            boolean z = view instanceof ara;
            im0 im0Var = this.c;
            if (z) {
                ara araVar = (ara) view;
                araVar.setExtraHeight(ol.M(6.0f));
                lm0 l = h0e.l(rtbVar);
                araVar.a0 = im0Var;
                araVar.b0 = l;
                araVar.A();
                araVar.B0 = this.d;
                araVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(ol.M(6.0f));
                aVar.U0 = true;
                aVar.T(im0Var, h0e.l(rtbVar), false);
            }
        }
    }
}
