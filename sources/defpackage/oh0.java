package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oh0 {
    public final y35 a;
    public final s45 b;
    public final tm0 c;
    public final tm0 d;
    public final tm0 e;
    public final t45 f;
    public final tm0 g;
    public final m35 h;
    public final v45 i;
    public final v45 j;
    public Runnable k;
    public final q45 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public ko5 p;

    public oh0(y35 y35Var, v35 v35Var) {
        this.a = y35Var;
        y35Var.a = new mh0(this, (byte) 0);
        s45 s45Var = new s45();
        this.b = s45Var;
        s45Var.a(v35Var.f());
        y35Var.G.add(new w35(s45Var, v35Var));
        this.d = new tm0(s45Var, s45Var, s45Var);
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
            tm0 tm0Var = new tm0(v45Var, v45Var2, s45Var);
            this.c = tm0Var;
            tm0Var.j = y35Var;
            tm0Var.k = true;
            t45 t45Var = new t45(v45Var, v45Var2);
            this.f = t45Var;
            tm0 tm0Var2 = new tm0(v45Var2, v45Var2, s45Var);
            this.g = tm0Var2;
            tm0Var2.j = y35Var;
            tm0 tm0Var3 = new tm0(t45Var, v45Var2, s45Var);
            this.e = tm0Var3;
            tm0Var3.j = y35Var;
            tm0Var3.k = true;
            this.l = m35Var.d(1);
            return;
        }
        this.l = u45.a;
        this.h = null;
        this.i = null;
        this.j = null;
        tm0 tm0Var4 = new tm0(s45Var, s45Var, s45Var);
        this.c = tm0Var4;
        tm0Var4.j = y35Var;
        this.f = null;
        this.e = tm0Var4;
        this.g = tm0Var4;
    }

    public static e45 a(y35 y35Var, q45 q45Var, s45 s45Var, View view) {
        e45 e45Var = new e45(q45Var);
        f45 f45Var = new f45(am.M(32.0f));
        f45 f45Var2 = new f45(am.M(56.0f));
        f45 f45Var3 = new f45(am.M(48.0f));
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
            e45Var.I = jwb.r1(0.627451f, s45Var2.b);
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
            e45Var.K = jwb.r1(0.8235294f, s45Var3.b);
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
            e45Var.I = jwb.r1(0.627451f, s45Var2.b);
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
            e45Var.K = jwb.r1(0.8235294f, s45Var3.b);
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
        return Math.max(am.M(8.0f), am.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return am.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - am.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = -g(i2);
        am.y3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final e45 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final e45 d(View view) {
        return c(this.a, this.l, this.b, view, am.M(28.0f), am.M(40.0f), am.M(30.0f));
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

    public final void j(FrameLayout frameLayout, ye9 ye9Var, View view, ewb ewbVar) {
        this.n = frameLayout;
        this.o = ye9Var;
        ye9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new nh0(ye9Var, frameLayout, (byte) 1);
        this.a.b(ye9Var);
        ye9Var.setClipToPadding(false);
        l(frameLayout, view, ewbVar);
    }

    public final void k(FrameLayout frameLayout, View view, ewb ewbVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, ewbVar);
    }

    public final void l(FrameLayout frameLayout, View view, ewb ewbVar) {
        if (view != null) {
            am.E2(view);
            frameLayout.addView(view, b1f.e(-1, -2, 48));
            boolean z = view instanceof qta;
            tm0 tm0Var = this.c;
            if (z) {
                qta qtaVar = (qta) view;
                qtaVar.setExtraHeight(am.M(6.0f));
                xm0 l = o2e.l(ewbVar);
                qtaVar.a0 = tm0Var;
                qtaVar.b0 = l;
                qtaVar.B();
                qtaVar.B0 = this.e;
                qtaVar.C0 = this.f;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(am.M(6.0f));
                aVar.U0 = true;
                aVar.T(tm0Var, o2e.l(ewbVar), false);
            }
        }
    }
}
