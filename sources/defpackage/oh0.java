package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final m45 a;
    public final j55 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final k55 f;
    public final tm0 g;
    public final b45 h;
    public final n55 i;
    public final n55 j;
    public Runnable k;
    public final e55 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public ip5 p;

    public oh0(m45 m45Var, j45 j45Var) {
        this.a = m45Var;
        m45Var.a = new mh0(this, (byte) 0);
        j55 j55Var = new j55();
        this.b = j55Var;
        j55Var.a(j45Var.h());
        m45Var.G.add(new k45(j55Var, j45Var));
        this.d = new tm0(j55Var, j55Var, j55Var);
        if (Build.VERSION.SDK_INT >= 31) {
            b45 b45Var = new b45();
            this.h = b45Var;
            n55 n55Var = new n55(j55Var);
            n55Var.f = j55Var;
            n55Var.h = b45Var.d(2);
            this.i = n55Var;
            n55 n55Var2 = new n55(j55Var);
            this.j = n55Var2;
            n55Var2.f = j55Var;
            n55Var2.h = b45Var.d(3);
            tm0 tm0Var = new tm0(n55Var, n55Var2, j55Var);
            this.c = tm0Var;
            tm0Var.j = m45Var;
            tm0Var.k = true;
            k55 k55Var = new k55(n55Var, n55Var2);
            this.f = k55Var;
            tm0 tm0Var2 = new tm0(n55Var2, n55Var2, j55Var);
            this.g = tm0Var2;
            tm0Var2.j = m45Var;
            tm0 tm0Var3 = new tm0(k55Var, n55Var2, j55Var);
            this.e = tm0Var3;
            tm0Var3.j = m45Var;
            tm0Var3.k = true;
            this.l = b45Var.d(1);
            return;
        }
        this.l = l55.a;
        this.h = null;
        this.i = null;
        this.j = null;
        tm0 tm0Var4 = new tm0(j55Var, j55Var, j55Var);
        this.c = tm0Var4;
        tm0Var4.j = m45Var;
        this.f = null;
        this.e = tm0Var4;
        this.g = tm0Var4;
    }

    public static s45 a(m45 m45Var, e55 e55Var, j55 j55Var, View view) {
        s45 s45Var = new s45(e55Var);
        t45 t45Var = new t45(bm.M(32.0f));
        t45 t45Var2 = new t45(bm.M(56.0f));
        t45 t45Var3 = new t45(bm.M(48.0f));
        if (s45Var.y != 1) {
            s45Var.y = 1;
            s45Var.w = true;
            s45Var.x = true;
            s45Var.invalidateSelf();
        }
        s45Var.H = j55Var;
        s45Var.w = true;
        s45Var.updateColors();
        s45Var.invalidateSelf();
        s45Var.J = (short) 160;
        j55 j55Var2 = s45Var.H;
        if (j55Var2 != null) {
            s45Var.I = eyb.p1(0.627451f, j55Var2.b);
        }
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.E = t45Var;
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.F = t45Var2;
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.L = (short) 210;
        j55 j55Var3 = s45Var.H;
        if (j55Var3 != null) {
            s45Var.K = eyb.p1(0.8235294f, j55Var3.b);
        }
        s45Var.x = true;
        s45Var.invalidateSelf();
        s45Var.G = t45Var3;
        s45Var.x = true;
        s45Var.invalidateSelf();
        m45Var.c.add(new l45(view, s45Var));
        return s45Var;
    }

    public static s45 c(m45 m45Var, e55 e55Var, j55 j55Var, View view, int i, int i2, int i3) {
        s45 s45Var = new s45(e55Var);
        if (s45Var.y != 4) {
            s45Var.y = 4;
            s45Var.w = true;
            s45Var.x = true;
            s45Var.invalidateSelf();
        }
        s45Var.H = j55Var;
        s45Var.w = true;
        s45Var.updateColors();
        s45Var.invalidateSelf();
        s45Var.J = (short) 160;
        j55 j55Var2 = s45Var.H;
        if (j55Var2 != null) {
            s45Var.I = eyb.p1(0.627451f, j55Var2.b);
        }
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.E = new t45(i);
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.F = new t45(i2);
        s45Var.w = true;
        s45Var.invalidateSelf();
        s45Var.L = (short) 210;
        j55 j55Var3 = s45Var.H;
        if (j55Var3 != null) {
            s45Var.K = eyb.p1(0.8235294f, j55Var3.b);
        }
        s45Var.x = true;
        s45Var.invalidateSelf();
        s45Var.G = new t45(i3);
        s45Var.x = true;
        s45Var.invalidateSelf();
        m45Var.c.add(new l45(view, s45Var));
        return s45Var;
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

    public final s45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final s45 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final n55 e() {
        if (m45.f().a) {
            return this.j;
        }
        return null;
    }

    public final n55 f() {
        if (m45.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, eg9 eg9Var, View view, ayb aybVar) {
        this.n = frameLayout;
        this.o = eg9Var;
        eg9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(eg9Var, frameLayout, (byte) 1);
        this.a.b(eg9Var);
        eg9Var.setClipToPadding(false);
        l(frameLayout, view, aybVar);
    }

    public final void k(FrameLayout frameLayout, View view, ayb aybVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, aybVar);
    }

    public final void l(FrameLayout frameLayout, View view, ayb aybVar) {
        if (view != null) {
            bm.E2(view);
            frameLayout.addView(view, j3f.e(-1, -2, 48));
            boolean z = view instanceof cva;
            tm0 tm0Var = this.c;
            if (z) {
                cva cvaVar = (cva) view;
                cvaVar.setExtraHeight(bm.M(6.0f));
                xm0 l = s4e.l(aybVar);
                cvaVar.a0 = tm0Var;
                cvaVar.b0 = l;
                cvaVar.B();
                cvaVar.B0 = this.e;
                cvaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.T(tm0Var, s4e.l(aybVar), false);
            }
        }
    }
}
