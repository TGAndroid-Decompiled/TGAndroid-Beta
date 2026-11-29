package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class fh0 {
    public final o05 a;
    public final h15 b;
    public final lm0 c;
    public final lm0 d;
    public final i15 e;
    public final lm0 f;
    public final c05 g;
    public final k15 h;
    public final k15 i;
    public Runnable j;
    public final f15 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public sk5 o;

    public fh0(o05 o05Var, l05 l05Var) {
        this.a = o05Var;
        o05Var.a = new zg0(this, (byte) 1);
        o05Var.d = new z05(hm.L(48.0f));
        h15 h15Var = new h15();
        this.b = h15Var;
        h15Var.a(l05Var.i());
        o05Var.E.add(new m05(h15Var, l05Var));
        if (Build.VERSION.SDK_INT >= 31) {
            c05 c05Var = new c05();
            this.g = c05Var;
            k15 k15Var = new k15(h15Var);
            k15Var.f = h15Var;
            k15Var.h = c05Var.d(2);
            this.h = k15Var;
            k15 k15Var2 = new k15(h15Var);
            this.i = k15Var2;
            k15Var2.f = h15Var;
            k15Var2.h = c05Var.d(3);
            lm0 lm0Var = new lm0(k15Var, k15Var2, h15Var);
            this.c = lm0Var;
            lm0Var.j = o05Var;
            lm0Var.k = true;
            i15 i15Var = new i15(k15Var, k15Var2);
            this.e = i15Var;
            lm0 lm0Var2 = new lm0(k15Var2, k15Var2, h15Var);
            this.f = lm0Var2;
            lm0Var2.j = o05Var;
            lm0 lm0Var3 = new lm0(i15Var, k15Var2, h15Var);
            this.d = lm0Var3;
            lm0Var3.j = o05Var;
            lm0Var3.k = true;
            this.k = c05Var.d(1);
            return;
        }
        this.k = j15.a;
        this.g = null;
        this.h = null;
        this.i = null;
        lm0 lm0Var4 = new lm0(h15Var, h15Var, h15Var);
        this.c = lm0Var4;
        lm0Var4.j = o05Var;
        this.e = null;
        this.d = lm0Var4;
        this.f = lm0Var4;
    }

    public static int e(int i) {
        return Math.max(hm.L(8.0f), hm.L(48.0f) - i);
    }

    public static int f(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return hm.L(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - hm.L(46.0f)) / 2));
    }

    public static void g(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -e(i);
        int i6 = -e(i2);
        hm.v3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final u05 a(View view) {
        u05 u05Var = new u05(this.k);
        v05 v05Var = new v05(hm.L(32.0f));
        v05 v05Var2 = new v05(hm.L(56.0f));
        v05 v05Var3 = new v05(hm.L(48.0f));
        if (u05Var.y != 1) {
            u05Var.y = 1;
            u05Var.w = true;
            u05Var.x = true;
            u05Var.invalidateSelf();
        }
        u05Var.H = this.b;
        u05Var.w = true;
        u05Var.updateColors();
        u05Var.invalidateSelf();
        u05Var.J = (short) 160;
        h15 h15Var = u05Var.H;
        if (h15Var != null) {
            u05Var.I = brb.p1(0.627451f, h15Var.b);
        }
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.E = v05Var;
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.F = v05Var2;
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.L = (short) 210;
        h15 h15Var2 = u05Var.H;
        if (h15Var2 != null) {
            u05Var.K = brb.p1(0.8235294f, h15Var2.b);
        }
        u05Var.x = true;
        u05Var.invalidateSelf();
        u05Var.G = v05Var3;
        u05Var.x = true;
        u05Var.invalidateSelf();
        this.a.c.add(new n05(view, u05Var));
        return u05Var;
    }

    public final u05 b(View view) {
        u05 u05Var = new u05(this.k);
        v05 v05Var = new v05(hm.L(28.0f));
        v05 v05Var2 = new v05(hm.L(40.0f));
        v05 v05Var3 = new v05(hm.L(30.0f));
        if (u05Var.y != 4) {
            u05Var.y = 4;
            u05Var.w = true;
            u05Var.x = true;
            u05Var.invalidateSelf();
        }
        u05Var.H = this.b;
        u05Var.w = true;
        u05Var.updateColors();
        u05Var.invalidateSelf();
        u05Var.J = (short) 160;
        h15 h15Var = u05Var.H;
        if (h15Var != null) {
            u05Var.I = brb.p1(0.627451f, h15Var.b);
        }
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.E = v05Var;
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.F = v05Var2;
        u05Var.w = true;
        u05Var.invalidateSelf();
        u05Var.L = (short) 210;
        h15 h15Var2 = u05Var.H;
        if (h15Var2 != null) {
            u05Var.K = brb.p1(0.8235294f, h15Var2.b);
        }
        u05Var.x = true;
        u05Var.invalidateSelf();
        u05Var.G = v05Var3;
        u05Var.x = true;
        u05Var.invalidateSelf();
        this.a.c.add(new n05(view, u05Var));
        return u05Var;
    }

    public final k15 c() {
        if (o05.f().a) {
            return this.i;
        }
        return null;
    }

    public final k15 d() {
        if (o05.f().a) {
            return this.h;
        }
        return null;
    }

    public final void h(FrameLayout frameLayout, u99 u99Var, View view, wqb wqbVar) {
        this.m = frameLayout;
        this.n = u99Var;
        u99Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new eh0(u99Var, frameLayout, (byte) 1);
        this.a.b(u99Var);
        u99Var.setClipToPadding(false);
        j(frameLayout, view, wqbVar);
    }

    public final void i(FrameLayout frameLayout, View view, wqb wqbVar) {
        this.m = frameLayout;
        this.n = null;
        j(frameLayout, view, wqbVar);
    }

    public final void j(FrameLayout frameLayout, View view, wqb wqbVar) {
        if (view != null) {
            hm.B2(view);
            frameLayout.addView(view, dve.e(-1, -2, 48));
            boolean z = view instanceof eoa;
            lm0 lm0Var = this.c;
            if (z) {
                eoa eoaVar = (eoa) view;
                eoaVar.setExtraHeight(hm.L(6.0f));
                om0 l = swd.l(wqbVar);
                eoaVar.S = lm0Var;
                eoaVar.T = l;
                eoaVar.t();
                eoaVar.v0 = this.d;
                eoaVar.w0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(hm.L(6.0f));
                aVar.U0 = true;
                aVar.Q(lm0Var, swd.l(wqbVar), false);
            }
        }
    }
}
