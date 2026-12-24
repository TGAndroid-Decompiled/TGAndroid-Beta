package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final x45 a;
    public final u55 b;
    public final sm0 c;
    public final sm0 d;
    public final sm0 e;
    public final v55 f;
    public final sm0 g;
    public final m45 h;
    public final y55 i;
    public final y55 j;
    public Runnable k;
    public final p55 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public vp5 p;

    public oh0(x45 x45Var, u45 u45Var) {
        this.a = x45Var;
        x45Var.a = new mh0(this, (byte) 0);
        u55 u55Var = new u55();
        this.b = u55Var;
        u55Var.a(u45Var.i());
        x45Var.G.add(new v45(u55Var, u45Var));
        this.d = new sm0(u55Var, u55Var, u55Var);
        if (Build.VERSION.SDK_INT >= 31) {
            m45 m45Var = new m45();
            this.h = m45Var;
            y55 y55Var = new y55(u55Var);
            y55Var.f = u55Var;
            y55Var.h = m45Var.d(2);
            this.i = y55Var;
            y55 y55Var2 = new y55(u55Var);
            this.j = y55Var2;
            y55Var2.f = u55Var;
            y55Var2.h = m45Var.d(3);
            sm0 sm0Var = new sm0(y55Var, y55Var2, u55Var);
            this.c = sm0Var;
            sm0Var.j = x45Var;
            sm0Var.k = true;
            v55 v55Var = new v55(y55Var, y55Var2);
            this.f = v55Var;
            sm0 sm0Var2 = new sm0(y55Var2, y55Var2, u55Var);
            this.g = sm0Var2;
            sm0Var2.j = x45Var;
            sm0 sm0Var3 = new sm0(v55Var, y55Var2, u55Var);
            this.e = sm0Var3;
            sm0Var3.j = x45Var;
            sm0Var3.k = true;
            this.l = m45Var.d(1);
            return;
        }
        this.l = w55.a;
        this.h = null;
        this.i = null;
        this.j = null;
        sm0 sm0Var4 = new sm0(u55Var, u55Var, u55Var);
        this.c = sm0Var4;
        sm0Var4.j = x45Var;
        this.f = null;
        this.e = sm0Var4;
        this.g = sm0Var4;
    }

    public static d55 a(x45 x45Var, p55 p55Var, u55 u55Var, View view) {
        d55 d55Var = new d55(p55Var);
        e55 e55Var = new e55(bm.M(32.0f));
        e55 e55Var2 = new e55(bm.M(56.0f));
        e55 e55Var3 = new e55(bm.M(48.0f));
        if (d55Var.y != 1) {
            d55Var.y = 1;
            d55Var.w = true;
            d55Var.x = true;
            d55Var.invalidateSelf();
        }
        d55Var.H = u55Var;
        d55Var.w = true;
        d55Var.updateColors();
        d55Var.invalidateSelf();
        d55Var.J = (short) 160;
        u55 u55Var2 = d55Var.H;
        if (u55Var2 != null) {
            d55Var.I = p0c.p1(0.627451f, u55Var2.b);
        }
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.E = e55Var;
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.F = e55Var2;
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.L = (short) 210;
        u55 u55Var3 = d55Var.H;
        if (u55Var3 != null) {
            d55Var.K = p0c.p1(0.8235294f, u55Var3.b);
        }
        d55Var.x = true;
        d55Var.invalidateSelf();
        d55Var.G = e55Var3;
        d55Var.x = true;
        d55Var.invalidateSelf();
        x45Var.c.add(new w45(view, d55Var));
        return d55Var;
    }

    public static d55 c(x45 x45Var, p55 p55Var, u55 u55Var, View view, int i, int i2, int i3) {
        d55 d55Var = new d55(p55Var);
        if (d55Var.y != 4) {
            d55Var.y = 4;
            d55Var.w = true;
            d55Var.x = true;
            d55Var.invalidateSelf();
        }
        d55Var.H = u55Var;
        d55Var.w = true;
        d55Var.updateColors();
        d55Var.invalidateSelf();
        d55Var.J = (short) 160;
        u55 u55Var2 = d55Var.H;
        if (u55Var2 != null) {
            d55Var.I = p0c.p1(0.627451f, u55Var2.b);
        }
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.E = new e55(i);
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.F = new e55(i2);
        d55Var.w = true;
        d55Var.invalidateSelf();
        d55Var.L = (short) 210;
        u55 u55Var3 = d55Var.H;
        if (u55Var3 != null) {
            d55Var.K = p0c.p1(0.8235294f, u55Var3.b);
        }
        d55Var.x = true;
        d55Var.invalidateSelf();
        d55Var.G = new e55(i3);
        d55Var.x = true;
        d55Var.invalidateSelf();
        x45Var.c.add(new w45(view, d55Var));
        return d55Var;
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
        bm.z3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final d55 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final d55 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final y55 e() {
        if (x45.f().a) {
            return this.j;
        }
        return null;
    }

    public final y55 f() {
        if (x45.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, bi9 bi9Var, View view, k0c k0cVar) {
        this.n = frameLayout;
        this.o = bi9Var;
        bi9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(bi9Var, frameLayout, (byte) 1);
        this.a.b(bi9Var);
        bi9Var.setClipToPadding(false);
        l(frameLayout, view, k0cVar);
    }

    public final void k(FrameLayout frameLayout, View view, k0c k0cVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, k0cVar);
    }

    public final void l(FrameLayout frameLayout, View view, k0c k0cVar) {
        if (view != null) {
            bm.F2(view);
            frameLayout.addView(view, o6f.e(-1, -2, 48));
            boolean z = view instanceof dxa;
            sm0 sm0Var = this.c;
            if (z) {
                dxa dxaVar = (dxa) view;
                dxaVar.setExtraHeight(bm.M(6.0f));
                vm0 m = v7e.m(k0cVar);
                dxaVar.a0 = sm0Var;
                dxaVar.b0 = m;
                dxaVar.B();
                dxaVar.B0 = this.e;
                dxaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.S(sm0Var, v7e.m(k0cVar), false);
            }
        }
    }
}
