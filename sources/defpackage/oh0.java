package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final j45 a;
    public final g55 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final h55 f;
    public final tm0 g;
    public final y35 h;
    public final k55 i;
    public final k55 j;
    public Runnable k;
    public final b55 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public fp5 p;

    public oh0(j45 j45Var, g45 g45Var) {
        this.a = j45Var;
        j45Var.a = new mh0(this, (byte) 0);
        g55 g55Var = new g55();
        this.b = g55Var;
        g55Var.a(g45Var.h());
        j45Var.G.add(new h45(g55Var, g45Var));
        this.d = new tm0(g55Var, g55Var, g55Var);
        if (Build.VERSION.SDK_INT >= 31) {
            y35 y35Var = new y35();
            this.h = y35Var;
            k55 k55Var = new k55(g55Var);
            k55Var.f = g55Var;
            k55Var.h = y35Var.d(2);
            this.i = k55Var;
            k55 k55Var2 = new k55(g55Var);
            this.j = k55Var2;
            k55Var2.f = g55Var;
            k55Var2.h = y35Var.d(3);
            tm0 tm0Var = new tm0(k55Var, k55Var2, g55Var);
            this.c = tm0Var;
            tm0Var.j = j45Var;
            tm0Var.k = true;
            h55 h55Var = new h55(k55Var, k55Var2);
            this.f = h55Var;
            tm0 tm0Var2 = new tm0(k55Var2, k55Var2, g55Var);
            this.g = tm0Var2;
            tm0Var2.j = j45Var;
            tm0 tm0Var3 = new tm0(h55Var, k55Var2, g55Var);
            this.e = tm0Var3;
            tm0Var3.j = j45Var;
            tm0Var3.k = true;
            this.l = y35Var.d(1);
            return;
        }
        this.l = i55.a;
        this.h = null;
        this.i = null;
        this.j = null;
        tm0 tm0Var4 = new tm0(g55Var, g55Var, g55Var);
        this.c = tm0Var4;
        tm0Var4.j = j45Var;
        this.f = null;
        this.e = tm0Var4;
        this.g = tm0Var4;
    }

    public static p45 a(j45 j45Var, b55 b55Var, g55 g55Var, View view) {
        p45 p45Var = new p45(b55Var);
        q45 q45Var = new q45(bm.M(32.0f));
        q45 q45Var2 = new q45(bm.M(56.0f));
        q45 q45Var3 = new q45(bm.M(48.0f));
        if (p45Var.y != 1) {
            p45Var.y = 1;
            p45Var.w = true;
            p45Var.x = true;
            p45Var.invalidateSelf();
        }
        p45Var.H = g55Var;
        p45Var.w = true;
        p45Var.updateColors();
        p45Var.invalidateSelf();
        p45Var.J = (short) 160;
        g55 g55Var2 = p45Var.H;
        if (g55Var2 != null) {
            p45Var.I = vxb.p1(0.627451f, g55Var2.b);
        }
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.E = q45Var;
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.F = q45Var2;
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.L = (short) 210;
        g55 g55Var3 = p45Var.H;
        if (g55Var3 != null) {
            p45Var.K = vxb.p1(0.8235294f, g55Var3.b);
        }
        p45Var.x = true;
        p45Var.invalidateSelf();
        p45Var.G = q45Var3;
        p45Var.x = true;
        p45Var.invalidateSelf();
        j45Var.c.add(new i45(view, p45Var));
        return p45Var;
    }

    public static p45 c(j45 j45Var, b55 b55Var, g55 g55Var, View view, int i, int i2, int i3) {
        p45 p45Var = new p45(b55Var);
        if (p45Var.y != 4) {
            p45Var.y = 4;
            p45Var.w = true;
            p45Var.x = true;
            p45Var.invalidateSelf();
        }
        p45Var.H = g55Var;
        p45Var.w = true;
        p45Var.updateColors();
        p45Var.invalidateSelf();
        p45Var.J = (short) 160;
        g55 g55Var2 = p45Var.H;
        if (g55Var2 != null) {
            p45Var.I = vxb.p1(0.627451f, g55Var2.b);
        }
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.E = new q45(i);
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.F = new q45(i2);
        p45Var.w = true;
        p45Var.invalidateSelf();
        p45Var.L = (short) 210;
        g55 g55Var3 = p45Var.H;
        if (g55Var3 != null) {
            p45Var.K = vxb.p1(0.8235294f, g55Var3.b);
        }
        p45Var.x = true;
        p45Var.invalidateSelf();
        p45Var.G = new q45(i3);
        p45Var.x = true;
        p45Var.invalidateSelf();
        j45Var.c.add(new i45(view, p45Var));
        return p45Var;
    }

    public static int g(int i) {
        return Math.max(bm.M(8.0f), bm.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return bm.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - bm.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        bm.y3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final p45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final p45 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final k55 e() {
        if (j45.f().a) {
            return this.j;
        }
        return null;
    }

    public final k55 f() {
        if (j45.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, ag9 ag9Var, View view, rxb rxbVar) {
        this.n = frameLayout;
        this.o = ag9Var;
        ag9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(ag9Var, frameLayout, (byte) 1);
        this.a.b(ag9Var);
        ag9Var.setClipToPadding(false);
        l(frameLayout, view, rxbVar);
    }

    public final void k(FrameLayout frameLayout, View view, rxb rxbVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, rxbVar);
    }

    public final void l(FrameLayout frameLayout, View view, rxb rxbVar) {
        if (view != null) {
            bm.E2(view);
            frameLayout.addView(view, x2f.e(-1, -2, 48));
            boolean z = view instanceof yua;
            tm0 tm0Var = this.c;
            if (z) {
                yua yuaVar = (yua) view;
                yuaVar.setExtraHeight(bm.M(6.0f));
                xm0 l = g4e.l(rxbVar);
                yuaVar.a0 = tm0Var;
                yuaVar.b0 = l;
                yuaVar.B();
                yuaVar.B0 = this.e;
                yuaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.T(tm0Var, g4e.l(rxbVar), false);
            }
        }
    }
}
