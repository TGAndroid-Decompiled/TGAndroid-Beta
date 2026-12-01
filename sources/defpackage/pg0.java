package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class pg0 {
    public final k15 a;
    public final e25 b;
    public final wl0 c;
    public final wl0 d;
    public final f25 e;
    public final wl0 f;
    public final y05 g;
    public final h25 h;
    public final h25 i;
    public Runnable j;
    public final c25 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public zl5 o;

    public pg0(k15 k15Var, h15 h15Var) {
        this.a = k15Var;
        k15Var.a = new ng0(this, (byte) 0);
        e25 e25Var = new e25();
        this.b = e25Var;
        e25Var.a(h15Var.g());
        k15Var.G.add(new i15(e25Var, h15Var));
        if (Build.VERSION.SDK_INT >= 31) {
            y05 y05Var = new y05();
            this.g = y05Var;
            h25 h25Var = new h25(e25Var);
            h25Var.f = e25Var;
            h25Var.h = y05Var.d(2);
            this.h = h25Var;
            h25 h25Var2 = new h25(e25Var);
            this.i = h25Var2;
            h25Var2.f = e25Var;
            h25Var2.h = y05Var.d(3);
            wl0 wl0Var = new wl0(h25Var, h25Var2, e25Var);
            this.c = wl0Var;
            wl0Var.j = k15Var;
            wl0Var.k = true;
            f25 f25Var = new f25(h25Var, h25Var2);
            this.e = f25Var;
            wl0 wl0Var2 = new wl0(h25Var2, h25Var2, e25Var);
            this.f = wl0Var2;
            wl0Var2.j = k15Var;
            wl0 wl0Var3 = new wl0(f25Var, h25Var2, e25Var);
            this.d = wl0Var3;
            wl0Var3.j = k15Var;
            wl0Var3.k = true;
            this.k = y05Var.d(1);
            return;
        }
        this.k = g25.a;
        this.g = null;
        this.h = null;
        this.i = null;
        wl0 wl0Var4 = new wl0(e25Var, e25Var, e25Var);
        this.c = wl0Var4;
        wl0Var4.j = k15Var;
        this.e = null;
        this.d = wl0Var4;
        this.f = wl0Var4;
    }

    public static q15 a(k15 k15Var, c25 c25Var, e25 e25Var, View view) {
        q15 q15Var = new q15(c25Var);
        r15 r15Var = new r15(gl.M(32.0f));
        r15 r15Var2 = new r15(gl.M(56.0f));
        r15 r15Var3 = new r15(gl.M(48.0f));
        if (q15Var.y != 1) {
            q15Var.y = 1;
            q15Var.w = true;
            q15Var.x = true;
            q15Var.invalidateSelf();
        }
        q15Var.H = e25Var;
        q15Var.w = true;
        q15Var.updateColors();
        q15Var.invalidateSelf();
        q15Var.J = (short) 160;
        e25 e25Var2 = q15Var.H;
        if (e25Var2 != null) {
            q15Var.I = ctb.p1(0.627451f, e25Var2.b);
        }
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.E = r15Var;
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.F = r15Var2;
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.L = (short) 210;
        e25 e25Var3 = q15Var.H;
        if (e25Var3 != null) {
            q15Var.K = ctb.p1(0.8235294f, e25Var3.b);
        }
        q15Var.x = true;
        q15Var.invalidateSelf();
        q15Var.G = r15Var3;
        q15Var.x = true;
        q15Var.invalidateSelf();
        k15Var.c.add(new j15(view, q15Var));
        return q15Var;
    }

    public static q15 c(k15 k15Var, c25 c25Var, e25 e25Var, View view, int i, int i2, int i3) {
        q15 q15Var = new q15(c25Var);
        if (q15Var.y != 4) {
            q15Var.y = 4;
            q15Var.w = true;
            q15Var.x = true;
            q15Var.invalidateSelf();
        }
        q15Var.H = e25Var;
        q15Var.w = true;
        q15Var.updateColors();
        q15Var.invalidateSelf();
        q15Var.J = (short) 160;
        e25 e25Var2 = q15Var.H;
        if (e25Var2 != null) {
            q15Var.I = ctb.p1(0.627451f, e25Var2.b);
        }
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.E = new r15(i);
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.F = new r15(i2);
        q15Var.w = true;
        q15Var.invalidateSelf();
        q15Var.L = (short) 210;
        e25 e25Var3 = q15Var.H;
        if (e25Var3 != null) {
            q15Var.K = ctb.p1(0.8235294f, e25Var3.b);
        }
        q15Var.x = true;
        q15Var.invalidateSelf();
        q15Var.G = new r15(i3);
        q15Var.x = true;
        q15Var.invalidateSelf();
        k15Var.c.add(new j15(view, q15Var));
        return q15Var;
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

    public final q15 b(View view) {
        return a(this.a, this.k, this.b, view);
    }

    public final q15 d(View view) {
        return c(this.a, this.k, this.b, view, gl.M(28.0f), gl.M(40.0f), gl.M(30.0f));
    }

    public final h25 e() {
        if (k15.f().a) {
            return this.i;
        }
        return null;
    }

    public final h25 f() {
        if (k15.f().a) {
            return this.h;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, tb9 tb9Var, View view, ysb ysbVar) {
        this.m = frameLayout;
        this.n = tb9Var;
        tb9Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new og0(tb9Var, frameLayout, (byte) 1);
        this.a.b(tb9Var);
        tb9Var.setClipToPadding(false);
        l(frameLayout, view, ysbVar);
    }

    public final void k(FrameLayout frameLayout, View view, ysb ysbVar) {
        this.m = frameLayout;
        this.n = null;
        l(frameLayout, view, ysbVar);
    }

    public final void l(FrameLayout frameLayout, View view, ysb ysbVar) {
        if (view != null) {
            gl.C2(view);
            frameLayout.addView(view, uxe.e(-1, -2, 48));
            boolean z = view instanceof kqa;
            wl0 wl0Var = this.c;
            if (z) {
                kqa kqaVar = (kqa) view;
                kqaVar.setExtraHeight(gl.M(6.0f));
                zl0 l = hzd.l(ysbVar);
                kqaVar.a0 = wl0Var;
                kqaVar.b0 = l;
                kqaVar.B();
                kqaVar.B0 = this.d;
                kqaVar.C0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(gl.M(6.0f));
                aVar.U0 = true;
                aVar.T(wl0Var, hzd.l(ysbVar), false);
            }
        }
    }
}
