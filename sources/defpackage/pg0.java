package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class pg0 {
    public final j15 a;
    public final d25 b;
    public final wl0 c;
    public final wl0 d;
    public final e25 e;
    public final wl0 f;
    public final x05 g;
    public final g25 h;
    public final g25 i;
    public Runnable j;
    public final b25 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public yl5 o;

    public pg0(j15 j15Var, g15 g15Var) {
        this.a = j15Var;
        j15Var.a = new ng0(this, (byte) 0);
        d25 d25Var = new d25();
        this.b = d25Var;
        d25Var.a(g15Var.g());
        j15Var.G.add(new h15(d25Var, g15Var));
        if (Build.VERSION.SDK_INT >= 31) {
            x05 x05Var = new x05();
            this.g = x05Var;
            g25 g25Var = new g25(d25Var);
            g25Var.f = d25Var;
            g25Var.h = x05Var.d(2);
            this.h = g25Var;
            g25 g25Var2 = new g25(d25Var);
            this.i = g25Var2;
            g25Var2.f = d25Var;
            g25Var2.h = x05Var.d(3);
            wl0 wl0Var = new wl0(g25Var, g25Var2, d25Var);
            this.c = wl0Var;
            wl0Var.j = j15Var;
            wl0Var.k = true;
            e25 e25Var = new e25(g25Var, g25Var2);
            this.e = e25Var;
            wl0 wl0Var2 = new wl0(g25Var2, g25Var2, d25Var);
            this.f = wl0Var2;
            wl0Var2.j = j15Var;
            wl0 wl0Var3 = new wl0(e25Var, g25Var2, d25Var);
            this.d = wl0Var3;
            wl0Var3.j = j15Var;
            wl0Var3.k = true;
            this.k = x05Var.d(1);
            return;
        }
        this.k = f25.a;
        this.g = null;
        this.h = null;
        this.i = null;
        wl0 wl0Var4 = new wl0(d25Var, d25Var, d25Var);
        this.c = wl0Var4;
        wl0Var4.j = j15Var;
        this.e = null;
        this.d = wl0Var4;
        this.f = wl0Var4;
    }

    public static p15 a(j15 j15Var, b25 b25Var, d25 d25Var, View view) {
        p15 p15Var = new p15(b25Var);
        q15 q15Var = new q15(gl.M(32.0f));
        q15 q15Var2 = new q15(gl.M(56.0f));
        q15 q15Var3 = new q15(gl.M(48.0f));
        if (p15Var.y != 1) {
            p15Var.y = 1;
            p15Var.w = true;
            p15Var.x = true;
            p15Var.invalidateSelf();
        }
        p15Var.H = d25Var;
        p15Var.w = true;
        p15Var.updateColors();
        p15Var.invalidateSelf();
        p15Var.J = (short) 160;
        d25 d25Var2 = p15Var.H;
        if (d25Var2 != null) {
            p15Var.I = etb.p1(0.627451f, d25Var2.b);
        }
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.E = q15Var;
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.F = q15Var2;
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.L = (short) 210;
        d25 d25Var3 = p15Var.H;
        if (d25Var3 != null) {
            p15Var.K = etb.p1(0.8235294f, d25Var3.b);
        }
        p15Var.x = true;
        p15Var.invalidateSelf();
        p15Var.G = q15Var3;
        p15Var.x = true;
        p15Var.invalidateSelf();
        j15Var.c.add(new i15(view, p15Var));
        return p15Var;
    }

    public static p15 c(j15 j15Var, b25 b25Var, d25 d25Var, View view, int i, int i2, int i3) {
        p15 p15Var = new p15(b25Var);
        if (p15Var.y != 4) {
            p15Var.y = 4;
            p15Var.w = true;
            p15Var.x = true;
            p15Var.invalidateSelf();
        }
        p15Var.H = d25Var;
        p15Var.w = true;
        p15Var.updateColors();
        p15Var.invalidateSelf();
        p15Var.J = (short) 160;
        d25 d25Var2 = p15Var.H;
        if (d25Var2 != null) {
            p15Var.I = etb.p1(0.627451f, d25Var2.b);
        }
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.E = new q15(i);
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.F = new q15(i2);
        p15Var.w = true;
        p15Var.invalidateSelf();
        p15Var.L = (short) 210;
        d25 d25Var3 = p15Var.H;
        if (d25Var3 != null) {
            p15Var.K = etb.p1(0.8235294f, d25Var3.b);
        }
        p15Var.x = true;
        p15Var.invalidateSelf();
        p15Var.G = new q15(i3);
        p15Var.x = true;
        p15Var.invalidateSelf();
        j15Var.c.add(new i15(view, p15Var));
        return p15Var;
    }

    public static int g(int i) {
        return Math.max(gl.M(8.0f), gl.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return gl.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - gl.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        gl.w3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final p15 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final p15 d(View view) {
        return c(this.a, this.k, this.b, view, gl.M(28.0f), gl.M(40.0f), gl.M(30.0f));
    }

    public final g25 e() {
        if (j15.f().a) {
            return this.i;
        }
        return null;
    }

    public final g25 f() {
        if (j15.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, ub9 ub9Var, View view, atb atbVar) {
        this.m = frameLayout;
        this.n = ub9Var;
        ub9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new og0(ub9Var, frameLayout, (byte) 1);
        this.a.b(ub9Var);
        ub9Var.setClipToPadding(false);
        l(frameLayout, view, atbVar);
    }

    public final void k(FrameLayout frameLayout, View view, atb atbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, atbVar);
    }

    public final void l(FrameLayout frameLayout, View view, atb atbVar) {
        if (view != null) {
            gl.C2(view);
            frameLayout.addView(view, vxe.e(-1, -2, 48));
            boolean z = view instanceof lqa;
            wl0 wl0Var = this.c;
            if (z) {
                lqa lqaVar = (lqa) view;
                lqaVar.setExtraHeight(gl.M(6.0f));
                zl0 l = izd.l(atbVar);
                lqaVar.a0 = wl0Var;
                lqaVar.b0 = l;
                lqaVar.B();
                lqaVar.B0 = this.d;
                lqaVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(gl.M(6.0f));
                aVar.U0 = true;
                aVar.T(wl0Var, izd.l(atbVar), false);
            }
        }
    }
}
