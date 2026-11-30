package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class eg0 {
    public final sz4 a;
    public final l05 b;
    public final ll0 c;
    public final ll0 d;
    public final m05 e;
    public final ll0 f;
    public final gz4 g;
    public final o05 h;
    public final o05 i;
    public Runnable j;
    public final j05 k;
    public boolean l;
    public FrameLayout m;
    public ViewGroup n;
    public xj5 o;

    public eg0(sz4 sz4Var, pz4 pz4Var) {
        this.a = sz4Var;
        sz4Var.a = new m0(this, (byte) 29);
        sz4Var.d = new d05(gl.M(48.0f));
        l05 l05Var = new l05();
        this.b = l05Var;
        l05Var.a(pz4Var.h());
        sz4Var.E.add(new qz4(l05Var, pz4Var));
        if (Build.VERSION.SDK_INT >= 31) {
            gz4 gz4Var = new gz4();
            this.g = gz4Var;
            o05 o05Var = new o05(l05Var);
            o05Var.f = l05Var;
            o05Var.h = gz4Var.d(2);
            this.h = o05Var;
            o05 o05Var2 = new o05(l05Var);
            this.i = o05Var2;
            o05Var2.f = l05Var;
            o05Var2.h = gz4Var.d(3);
            ll0 ll0Var = new ll0(o05Var, o05Var2, l05Var);
            this.c = ll0Var;
            ll0Var.j = sz4Var;
            ll0Var.k = true;
            m05 m05Var = new m05(o05Var, o05Var2);
            this.e = m05Var;
            ll0 ll0Var2 = new ll0(o05Var2, o05Var2, l05Var);
            this.f = ll0Var2;
            ll0Var2.j = sz4Var;
            ll0 ll0Var3 = new ll0(m05Var, o05Var2, l05Var);
            this.d = ll0Var3;
            ll0Var3.j = sz4Var;
            ll0Var3.k = true;
            this.k = gz4Var.d(1);
            return;
        }
        this.k = n05.a;
        this.g = null;
        this.h = null;
        this.i = null;
        ll0 ll0Var4 = new ll0(l05Var, l05Var, l05Var);
        this.c = ll0Var4;
        ll0Var4.j = sz4Var;
        this.e = null;
        this.d = ll0Var4;
        this.f = ll0Var4;
    }

    public static int e(int i) {
        return Math.max(gl.M(8.0f), gl.M(48.0f) - i);
    }

    public static int f(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return gl.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - gl.M(46.0f)) / 2));
    }

    public static void g(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -e(i);
        int i6 = -e(i2);
        gl.w3(viewGroup, 0, i5, 0, i6);
        viewGroup.setPadding(0, (i + i3) - i5, 0, (i2 + i4) - i6);
    }

    public final yz4 a(View view) {
        yz4 yz4Var = new yz4(this.k);
        zz4 zz4Var = new zz4(gl.M(32.0f));
        zz4 zz4Var2 = new zz4(gl.M(56.0f));
        zz4 zz4Var3 = new zz4(gl.M(48.0f));
        if (yz4Var.y != 1) {
            yz4Var.y = 1;
            yz4Var.w = true;
            yz4Var.x = true;
            yz4Var.invalidateSelf();
        }
        yz4Var.H = this.b;
        yz4Var.w = true;
        yz4Var.updateColors();
        yz4Var.invalidateSelf();
        yz4Var.J = (short) 160;
        l05 l05Var = yz4Var.H;
        if (l05Var != null) {
            yz4Var.I = pqb.p1(0.627451f, l05Var.b);
        }
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.E = zz4Var;
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.F = zz4Var2;
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.L = (short) 210;
        l05 l05Var2 = yz4Var.H;
        if (l05Var2 != null) {
            yz4Var.K = pqb.p1(0.8235294f, l05Var2.b);
        }
        yz4Var.x = true;
        yz4Var.invalidateSelf();
        yz4Var.G = zz4Var3;
        yz4Var.x = true;
        yz4Var.invalidateSelf();
        this.a.c.add(new rz4(view, yz4Var));
        return yz4Var;
    }

    public final yz4 b(View view) {
        yz4 yz4Var = new yz4(this.k);
        zz4 zz4Var = new zz4(gl.M(28.0f));
        zz4 zz4Var2 = new zz4(gl.M(40.0f));
        zz4 zz4Var3 = new zz4(gl.M(30.0f));
        if (yz4Var.y != 4) {
            yz4Var.y = 4;
            yz4Var.w = true;
            yz4Var.x = true;
            yz4Var.invalidateSelf();
        }
        yz4Var.H = this.b;
        yz4Var.w = true;
        yz4Var.updateColors();
        yz4Var.invalidateSelf();
        yz4Var.J = (short) 160;
        l05 l05Var = yz4Var.H;
        if (l05Var != null) {
            yz4Var.I = pqb.p1(0.627451f, l05Var.b);
        }
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.E = zz4Var;
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.F = zz4Var2;
        yz4Var.w = true;
        yz4Var.invalidateSelf();
        yz4Var.L = (short) 210;
        l05 l05Var2 = yz4Var.H;
        if (l05Var2 != null) {
            yz4Var.K = pqb.p1(0.8235294f, l05Var2.b);
        }
        yz4Var.x = true;
        yz4Var.invalidateSelf();
        yz4Var.G = zz4Var3;
        yz4Var.x = true;
        yz4Var.invalidateSelf();
        this.a.c.add(new rz4(view, yz4Var));
        return yz4Var;
    }

    public final o05 c() {
        if (sz4.f().a) {
            return this.i;
        }
        return null;
    }

    public final o05 d() {
        if (sz4.f().a) {
            return this.h;
        }
        return null;
    }

    public final void h(FrameLayout frameLayout, l99 l99Var, View view, kqb kqbVar) {
        this.m = frameLayout;
        this.n = l99Var;
        l99Var.setCaptureSectionsDecoratorAllowed(true);
        this.o = new dg0(l99Var, frameLayout, (byte) 1);
        this.a.b(l99Var);
        l99Var.setClipToPadding(false);
        j(frameLayout, view, kqbVar);
    }

    public final void i(FrameLayout frameLayout, View view, kqb kqbVar) {
        this.m = frameLayout;
        this.n = null;
        j(frameLayout, view, kqbVar);
    }

    public final void j(FrameLayout frameLayout, View view, kqb kqbVar) {
        if (view != null) {
            gl.C2(view);
            frameLayout.addView(view, que.e(-1, -2, 48));
            boolean z = view instanceof vna;
            ll0 ll0Var = this.c;
            if (z) {
                vna vnaVar = (vna) view;
                vnaVar.setExtraHeight(gl.M(6.0f));
                ol0 l = awd.l(kqbVar);
                vnaVar.S = ll0Var;
                vnaVar.T = l;
                vnaVar.s();
                vnaVar.v0 = this.d;
                vnaVar.w0 = this.e;
            } else if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(gl.M(6.0f));
                aVar.U0 = true;
                aVar.P(ll0Var, awd.l(kqbVar), false);
            }
        }
    }
}
