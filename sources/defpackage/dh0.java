package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class dh0 {
    public final n25 a;
    public final h35 b;
    public final jm0 c;
    public final jm0 d;
    public final i35 e;
    public final jm0 f;
    public final b25 g;
    public final k35 h;
    public final k35 i;
    public Runnable j;
    public final f35 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public bn5 o;

    public dh0(n25 n25Var, k25 k25Var) {
        this.a = n25Var;
        n25Var.a = new bh0(this, (byte) 0);
        h35 h35Var = new h35();
        this.b = h35Var;
        h35Var.a(k25Var.g());
        n25Var.G.add(new l25(h35Var, k25Var));
        if (Build.VERSION.SDK_INT >= 31) {
            b25 b25Var = new b25();
            this.g = b25Var;
            k35 k35Var = new k35(h35Var);
            k35Var.f = h35Var;
            k35Var.h = b25Var.d(2);
            this.h = k35Var;
            k35 k35Var2 = new k35(h35Var);
            this.i = k35Var2;
            k35Var2.f = h35Var;
            k35Var2.h = b25Var.d(3);
            jm0 jm0Var = new jm0(k35Var, k35Var2, h35Var);
            this.c = jm0Var;
            jm0Var.j = n25Var;
            jm0Var.k = true;
            i35 i35Var = new i35(k35Var, k35Var2);
            this.e = i35Var;
            jm0 jm0Var2 = new jm0(k35Var2, k35Var2, h35Var);
            this.f = jm0Var2;
            jm0Var2.j = n25Var;
            jm0 jm0Var3 = new jm0(i35Var, k35Var2, h35Var);
            this.d = jm0Var3;
            jm0Var3.j = n25Var;
            jm0Var3.k = true;
            this.k = b25Var.d(1);
            return;
        }
        this.k = j35.a;
        this.g = null;
        this.h = null;
        this.i = null;
        jm0 jm0Var4 = new jm0(h35Var, h35Var, h35Var);
        this.c = jm0Var4;
        jm0Var4.j = n25Var;
        this.e = null;
        this.d = jm0Var4;
        this.f = jm0Var4;
    }

    public static t25 a(n25 n25Var, f35 f35Var, h35 h35Var, View view) {
        t25 t25Var = new t25(f35Var);
        u25 u25Var = new u25(pl.M(32.0f));
        u25 u25Var2 = new u25(pl.M(56.0f));
        u25 u25Var3 = new u25(pl.M(48.0f));
        if (t25Var.y != 1) {
            t25Var.y = 1;
            t25Var.w = true;
            t25Var.x = true;
            t25Var.invalidateSelf();
        }
        t25Var.H = h35Var;
        t25Var.w = true;
        t25Var.updateColors();
        t25Var.invalidateSelf();
        t25Var.J = (short) 160;
        h35 h35Var2 = t25Var.H;
        if (h35Var2 != null) {
            t25Var.I = lvb.p1(0.627451f, h35Var2.b);
        }
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.E = u25Var;
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.F = u25Var2;
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.L = (short) 210;
        h35 h35Var3 = t25Var.H;
        if (h35Var3 != null) {
            t25Var.K = lvb.p1(0.8235294f, h35Var3.b);
        }
        t25Var.x = true;
        t25Var.invalidateSelf();
        t25Var.G = u25Var3;
        t25Var.x = true;
        t25Var.invalidateSelf();
        n25Var.c.add(new m25(view, t25Var));
        return t25Var;
    }

    public static t25 c(n25 n25Var, f35 f35Var, h35 h35Var, View view, int i, int i2, int i3) {
        t25 t25Var = new t25(f35Var);
        if (t25Var.y != 4) {
            t25Var.y = 4;
            t25Var.w = true;
            t25Var.x = true;
            t25Var.invalidateSelf();
        }
        t25Var.H = h35Var;
        t25Var.w = true;
        t25Var.updateColors();
        t25Var.invalidateSelf();
        t25Var.J = (short) 160;
        h35 h35Var2 = t25Var.H;
        if (h35Var2 != null) {
            t25Var.I = lvb.p1(0.627451f, h35Var2.b);
        }
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.E = new u25(i);
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.F = new u25(i2);
        t25Var.w = true;
        t25Var.invalidateSelf();
        t25Var.L = (short) 210;
        h35 h35Var3 = t25Var.H;
        if (h35Var3 != null) {
            t25Var.K = lvb.p1(0.8235294f, h35Var3.b);
        }
        t25Var.x = true;
        t25Var.invalidateSelf();
        t25Var.G = new u25(i3);
        t25Var.x = true;
        t25Var.invalidateSelf();
        n25Var.c.add(new m25(view, t25Var));
        return t25Var;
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

    public final t25 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final t25 d(View view) {
        return c(this.a, this.k, this.b, view, pl.M(28.0f), pl.M(40.0f), pl.M(30.0f));
    }

    public final k35 e() {
        if (n25.f().a) {
            return this.i;
        }
        return null;
    }

    public final k35 f() {
        if (n25.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, td9 td9Var, View view, hvb hvbVar) {
        this.m = frameLayout;
        this.n = td9Var;
        td9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new ch0(td9Var, frameLayout, (byte) 1);
        this.a.b(td9Var);
        td9Var.setClipToPadding(false);
        l(frameLayout, view, hvbVar);
    }

    public final void k(FrameLayout frameLayout, View view, hvb hvbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, hvbVar);
    }

    public final void l(FrameLayout frameLayout, View view, hvb hvbVar) {
        if (view != null) {
            pl.D2(view);
            frameLayout.addView(view, j0f.e(-1, -2, 48));
            boolean z = view instanceof nsa;
            jm0 jm0Var = this.c;
            if (z) {
                nsa nsaVar = (nsa) view;
                nsaVar.setExtraHeight(pl.M(6.0f));
                mm0 l = x1e.l(hvbVar);
                nsaVar.a0 = jm0Var;
                nsaVar.b0 = l;
                nsaVar.B();
                nsaVar.B0 = this.d;
                nsaVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(pl.M(6.0f));
                aVar.U0 = true;
                aVar.T(jm0Var, x1e.l(hvbVar), false);
            }
        }
    }
}
