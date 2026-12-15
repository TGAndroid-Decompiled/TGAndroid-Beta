package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final l45 a;
    public final i55 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final j55 f;
    public final tm0 g;
    public final a45 h;
    public final m55 i;
    public final m55 j;
    public Runnable k;
    public final d55 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public hp5 p;

    public oh0(l45 l45Var, i45 i45Var) {
        this.a = l45Var;
        l45Var.a = new mh0(this, (byte) 0);
        i55 i55Var = new i55();
        this.b = i55Var;
        i55Var.a(i45Var.h());
        l45Var.G.add(new j45(i55Var, i45Var));
        this.d = new tm0(i55Var, i55Var, i55Var);
        if (Build.VERSION.SDK_INT >= 31) {
            a45 a45Var = new a45();
            this.h = a45Var;
            m55 m55Var = new m55(i55Var);
            m55Var.f = i55Var;
            m55Var.h = a45Var.d(2);
            this.i = m55Var;
            m55 m55Var2 = new m55(i55Var);
            this.j = m55Var2;
            m55Var2.f = i55Var;
            m55Var2.h = a45Var.d(3);
            tm0 tm0Var = new tm0(m55Var, m55Var2, i55Var);
            this.c = tm0Var;
            tm0Var.j = l45Var;
            tm0Var.k = true;
            j55 j55Var = new j55(m55Var, m55Var2);
            this.f = j55Var;
            tm0 tm0Var2 = new tm0(m55Var2, m55Var2, i55Var);
            this.g = tm0Var2;
            tm0Var2.j = l45Var;
            tm0 tm0Var3 = new tm0(j55Var, m55Var2, i55Var);
            this.e = tm0Var3;
            tm0Var3.j = l45Var;
            tm0Var3.k = true;
            this.l = a45Var.d(1);
            return;
        }
        this.l = k55.a;
        this.h = null;
        this.i = null;
        this.j = null;
        tm0 tm0Var4 = new tm0(i55Var, i55Var, i55Var);
        this.c = tm0Var4;
        tm0Var4.j = l45Var;
        this.f = null;
        this.e = tm0Var4;
        this.g = tm0Var4;
    }

    public static r45 a(l45 l45Var, d55 d55Var, i55 i55Var, View view) {
        r45 r45Var = new r45(d55Var);
        s45 s45Var = new s45(bm.M(32.0f));
        s45 s45Var2 = new s45(bm.M(56.0f));
        s45 s45Var3 = new s45(bm.M(48.0f));
        if (r45Var.y != 1) {
            r45Var.y = 1;
            r45Var.w = true;
            r45Var.x = true;
            r45Var.invalidateSelf();
        }
        r45Var.H = i55Var;
        r45Var.w = true;
        r45Var.updateColors();
        r45Var.invalidateSelf();
        r45Var.J = (short) 160;
        i55 i55Var2 = r45Var.H;
        if (i55Var2 != null) {
            r45Var.I = cyb.p1(0.627451f, i55Var2.b);
        }
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.E = s45Var;
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.F = s45Var2;
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.L = (short) 210;
        i55 i55Var3 = r45Var.H;
        if (i55Var3 != null) {
            r45Var.K = cyb.p1(0.8235294f, i55Var3.b);
        }
        r45Var.x = true;
        r45Var.invalidateSelf();
        r45Var.G = s45Var3;
        r45Var.x = true;
        r45Var.invalidateSelf();
        l45Var.c.add(new k45(view, r45Var));
        return r45Var;
    }

    public static r45 c(l45 l45Var, d55 d55Var, i55 i55Var, View view, int i, int i2, int i3) {
        r45 r45Var = new r45(d55Var);
        if (r45Var.y != 4) {
            r45Var.y = 4;
            r45Var.w = true;
            r45Var.x = true;
            r45Var.invalidateSelf();
        }
        r45Var.H = i55Var;
        r45Var.w = true;
        r45Var.updateColors();
        r45Var.invalidateSelf();
        r45Var.J = (short) 160;
        i55 i55Var2 = r45Var.H;
        if (i55Var2 != null) {
            r45Var.I = cyb.p1(0.627451f, i55Var2.b);
        }
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.E = new s45(i);
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.F = new s45(i2);
        r45Var.w = true;
        r45Var.invalidateSelf();
        r45Var.L = (short) 210;
        i55 i55Var3 = r45Var.H;
        if (i55Var3 != null) {
            r45Var.K = cyb.p1(0.8235294f, i55Var3.b);
        }
        r45Var.x = true;
        r45Var.invalidateSelf();
        r45Var.G = new s45(i3);
        r45Var.x = true;
        r45Var.invalidateSelf();
        l45Var.c.add(new k45(view, r45Var));
        return r45Var;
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

    public final r45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final r45 d(View view) {
        return c(this.a, this.l, this.b, view, bm.M(28.0f), bm.M(40.0f), bm.M(30.0f));
    }

    public final m55 e() {
        if (l45.f().a) {
            return this.j;
        }
        return null;
    }

    public final m55 f() {
        if (l45.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, dg9 dg9Var, View view, yxb yxbVar) {
        this.n = frameLayout;
        this.o = dg9Var;
        dg9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(dg9Var, frameLayout, (byte) 1);
        this.a.b(dg9Var);
        dg9Var.setClipToPadding(false);
        l(frameLayout, view, yxbVar);
    }

    public final void k(FrameLayout frameLayout, View view, yxb yxbVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, yxbVar);
    }

    public final void l(FrameLayout frameLayout, View view, yxb yxbVar) {
        if (view != null) {
            bm.E2(view);
            frameLayout.addView(view, h3f.e(-1, -2, 48));
            boolean z = view instanceof bva;
            tm0 tm0Var = this.c;
            if (z) {
                bva bvaVar = (bva) view;
                bvaVar.setExtraHeight(bm.M(6.0f));
                xm0 l = q4e.l(yxbVar);
                bvaVar.a0 = tm0Var;
                bvaVar.b0 = l;
                bvaVar.B();
                bvaVar.B0 = this.e;
                bvaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(bm.M(6.0f));
                aVar.U0 = true;
                aVar.T(tm0Var, q4e.l(yxbVar), false);
            }
        }
    }
}
