package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class nh0 {
    public final y35 a;
    public final s45 b;
    public final sm0 c;
    public final sm0 d;
    public final sm0 e;
    public final t45 f;
    public final sm0 g;
    public final m35 h;
    public final v45 i;
    public final v45 j;
    public Runnable k;
    public final q45 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public lo5 p;

    public nh0(y35 y35Var, v35 v35Var) {
        this.a = y35Var;
        y35Var.a = new lh0(this, (byte) 0);
        s45 s45Var = new s45();
        this.b = s45Var;
        s45Var.a(v35Var.g());
        y35Var.G.add(new w35(s45Var, v35Var));
        this.d = new sm0(s45Var, s45Var, s45Var);
        if (Build.VERSION.SDK_INT >= 31) {
            m35 m35Var = new m35();
            this.h = m35Var;
            v45 v45Var = new v45(s45Var);
            v45Var.f = s45Var;
            v45Var.h = m35Var.d(2);
            this.i = v45Var;
            v45 v45Var2 = new v45(s45Var);
            this.j = v45Var2;
            v45Var2.f = s45Var;
            v45Var2.h = m35Var.d(3);
            sm0 sm0Var = new sm0(v45Var, v45Var2, s45Var);
            this.c = sm0Var;
            sm0Var.j = y35Var;
            sm0Var.k = true;
            t45 t45Var = new t45(v45Var, v45Var2);
            this.f = t45Var;
            sm0 sm0Var2 = new sm0(v45Var2, v45Var2, s45Var);
            this.g = sm0Var2;
            sm0Var2.j = y35Var;
            sm0 sm0Var3 = new sm0(t45Var, v45Var2, s45Var);
            this.e = sm0Var3;
            sm0Var3.j = y35Var;
            sm0Var3.k = true;
            this.l = m35Var.d(1);
            return;
        }
        this.l = u45.a;
        this.h = null;
        this.i = null;
        this.j = null;
        sm0 sm0Var4 = new sm0(s45Var, s45Var, s45Var);
        this.c = sm0Var4;
        sm0Var4.j = y35Var;
        this.f = null;
        this.e = sm0Var4;
        this.g = sm0Var4;
    }

    public static e45 a(y35 y35Var, q45 q45Var, s45 s45Var, View view) {
        e45 e45Var = new e45(q45Var);
        f45 f45Var = new f45(bm.M(32.0f));
        f45 f45Var2 = new f45(bm.M(56.0f));
        f45 f45Var3 = new f45(bm.M(48.0f));
        if (e45Var.y != 1) {
            e45Var.y = 1;
            e45Var.w = true;
            e45Var.x = true;
            e45Var.invalidateSelf();
        }
        e45Var.H = s45Var;
        e45Var.w = true;
        e45Var.updateColors();
        e45Var.invalidateSelf();
        e45Var.J = (short) 160;
        s45 s45Var2 = e45Var.H;
        if (s45Var2 != null) {
            e45Var.I = nwb.r1(0.627451f, s45Var2.b);
        }
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.E = f45Var;
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.F = f45Var2;
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.L = (short) 210;
        s45 s45Var3 = e45Var.H;
        if (s45Var3 != null) {
            e45Var.K = nwb.r1(0.8235294f, s45Var3.b);
        }
        e45Var.x = true;
        e45Var.invalidateSelf();
        e45Var.G = f45Var3;
        e45Var.x = true;
        e45Var.invalidateSelf();
        y35Var.c.add(new x35(view, e45Var));
        return e45Var;
    }

    public static e45 c(y35 y35Var, q45 q45Var, s45 s45Var, View view, int i, int i2, int i3) {
        e45 e45Var = new e45(q45Var);
        if (e45Var.y != 4) {
            e45Var.y = 4;
            e45Var.w = true;
            e45Var.x = true;
            e45Var.invalidateSelf();
        }
        e45Var.H = s45Var;
        e45Var.w = true;
        e45Var.updateColors();
        e45Var.invalidateSelf();
        e45Var.J = (short) 160;
        s45 s45Var2 = e45Var.H;
        if (s45Var2 != null) {
            e45Var.I = nwb.r1(0.627451f, s45Var2.b);
        }
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.E = new f45(i);
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.F = new f45(i2);
        e45Var.w = true;
        e45Var.invalidateSelf();
        e45Var.L = (short) 210;
        s45 s45Var3 = e45Var.H;
        if (s45Var3 != null) {
            e45Var.K = nwb.r1(0.8235294f, s45Var3.b);
        }
        e45Var.x = true;
        e45Var.invalidateSelf();
        e45Var.G = new f45(i3);
        e45Var.x = true;
        e45Var.invalidateSelf();
        y35Var.c.add(new x35(view, e45Var));
        return e45Var;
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

    public final e45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final e45 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final v45 e() {
        if (y35.f().a) {
            return this.j;
        }
        return null;
    }

    public final v45 f() {
        if (y35.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, hf9 hf9Var, View view, iwb iwbVar) {
        this.n = frameLayout;
        this.o = hf9Var;
        hf9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new mh0(hf9Var, frameLayout, (byte) 1);
        this.a.b(hf9Var);
        hf9Var.setClipToPadding(false);
        l(frameLayout, view, iwbVar);
    }

    public final void k(FrameLayout frameLayout, View view, iwb iwbVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, iwbVar);
    }

    public final void l(FrameLayout frameLayout, View view, iwb iwbVar) {
        if (view != null) {
            bm.E2(view);
            frameLayout.addView(view, k1f.e(-1, -2, 48));
            boolean z = view instanceof xta;
            sm0 sm0Var = this.c;
            if (z) {
                xta xtaVar = (xta) view;
                xtaVar.setExtraHeight(bm.M(6.0f));
                wm0 l = v2e.l(iwbVar);
                xtaVar.a0 = sm0Var;
                xtaVar.b0 = l;
                xtaVar.B();
                xtaVar.B0 = this.e;
                xtaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.T(sm0Var, v2e.l(iwbVar), false);
            }
        }
    }
}
