package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final o45 a;
    public final l55 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final m55 f;
    public final tm0 g;
    public final d45 h;
    public final p55 i;
    public final p55 j;
    public Runnable k;
    public final g55 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public kp5 p;

    public oh0(o45 o45Var, l45 l45Var) {
        this.a = o45Var;
        o45Var.a = new mh0(this, (byte) 0);
        l55 l55Var = new l55();
        this.b = l55Var;
        l55Var.a(l45Var.h());
        o45Var.G.add(new m45(l55Var, l45Var));
        this.d = new tm0(l55Var, l55Var, l55Var);
        if (Build.VERSION.SDK_INT >= 31) {
            d45 d45Var = new d45();
            this.h = d45Var;
            p55 p55Var = new p55(l55Var);
            p55Var.f = l55Var;
            p55Var.h = d45Var.d(2);
            this.i = p55Var;
            p55 p55Var2 = new p55(l55Var);
            this.j = p55Var2;
            p55Var2.f = l55Var;
            p55Var2.h = d45Var.d(3);
            tm0 tm0Var = new tm0(p55Var, p55Var2, l55Var);
            this.c = tm0Var;
            tm0Var.j = o45Var;
            tm0Var.k = true;
            m55 m55Var = new m55(p55Var, p55Var2);
            this.f = m55Var;
            tm0 tm0Var2 = new tm0(p55Var2, p55Var2, l55Var);
            this.g = tm0Var2;
            tm0Var2.j = o45Var;
            tm0 tm0Var3 = new tm0(m55Var, p55Var2, l55Var);
            this.e = tm0Var3;
            tm0Var3.j = o45Var;
            tm0Var3.k = true;
            this.l = d45Var.d(1);
            return;
        }
        this.l = n55.a;
        this.h = null;
        this.i = null;
        this.j = null;
        tm0 tm0Var4 = new tm0(l55Var, l55Var, l55Var);
        this.c = tm0Var4;
        tm0Var4.j = o45Var;
        this.f = null;
        this.e = tm0Var4;
        this.g = tm0Var4;
    }

    public static u45 a(o45 o45Var, g55 g55Var, l55 l55Var, View view) {
        u45 u45Var = new u45(g55Var);
        v45 v45Var = new v45(bm.M(32.0f));
        v45 v45Var2 = new v45(bm.M(56.0f));
        v45 v45Var3 = new v45(bm.M(48.0f));
        if (u45Var.y != 1) {
            u45Var.y = 1;
            u45Var.w = true;
            u45Var.x = true;
            u45Var.invalidateSelf();
        }
        u45Var.H = l55Var;
        u45Var.w = true;
        u45Var.updateColors();
        u45Var.invalidateSelf();
        u45Var.J = (short) 160;
        l55 l55Var2 = u45Var.H;
        if (l55Var2 != null) {
            u45Var.I = gyb.p1(0.627451f, l55Var2.b);
        }
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.E = v45Var;
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.F = v45Var2;
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.L = (short) 210;
        l55 l55Var3 = u45Var.H;
        if (l55Var3 != null) {
            u45Var.K = gyb.p1(0.8235294f, l55Var3.b);
        }
        u45Var.x = true;
        u45Var.invalidateSelf();
        u45Var.G = v45Var3;
        u45Var.x = true;
        u45Var.invalidateSelf();
        o45Var.c.add(new n45(view, u45Var));
        return u45Var;
    }

    public static u45 c(o45 o45Var, g55 g55Var, l55 l55Var, View view, int i, int i2, int i3) {
        u45 u45Var = new u45(g55Var);
        if (u45Var.y != 4) {
            u45Var.y = 4;
            u45Var.w = true;
            u45Var.x = true;
            u45Var.invalidateSelf();
        }
        u45Var.H = l55Var;
        u45Var.w = true;
        u45Var.updateColors();
        u45Var.invalidateSelf();
        u45Var.J = (short) 160;
        l55 l55Var2 = u45Var.H;
        if (l55Var2 != null) {
            u45Var.I = gyb.p1(0.627451f, l55Var2.b);
        }
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.E = new v45(i);
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.F = new v45(i2);
        u45Var.w = true;
        u45Var.invalidateSelf();
        u45Var.L = (short) 210;
        l55 l55Var3 = u45Var.H;
        if (l55Var3 != null) {
            u45Var.K = gyb.p1(0.8235294f, l55Var3.b);
        }
        u45Var.x = true;
        u45Var.invalidateSelf();
        u45Var.G = new v45(i3);
        u45Var.x = true;
        u45Var.invalidateSelf();
        o45Var.c.add(new n45(view, u45Var));
        return u45Var;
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

    public final u45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final u45 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final p55 e() {
        if (o45.f().a) {
            return this.j;
        }
        return null;
    }

    public final p55 f() {
        if (o45.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, gg9 gg9Var, View view, cyb cybVar) {
        this.n = frameLayout;
        this.o = gg9Var;
        gg9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(gg9Var, frameLayout, (byte) 1);
        this.a.b(gg9Var);
        gg9Var.setClipToPadding(false);
        l(frameLayout, view, cybVar);
    }

    public final void k(FrameLayout frameLayout, View view, cyb cybVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, cybVar);
    }

    public final void l(FrameLayout frameLayout, View view, cyb cybVar) {
        if (view != null) {
            bm.E2(view);
            frameLayout.addView(view, l3f.e(-1, -2, 48));
            boolean z = view instanceof eva;
            tm0 tm0Var = this.c;
            if (z) {
                eva evaVar = (eva) view;
                evaVar.setExtraHeight(bm.M(6.0f));
                xm0 l = u4e.l(cybVar);
                evaVar.a0 = tm0Var;
                evaVar.b0 = l;
                evaVar.B();
                evaVar.B0 = this.e;
                evaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.T(tm0Var, u4e.l(cybVar), false);
            }
        }
    }
}
