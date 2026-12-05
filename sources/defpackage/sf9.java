package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class sf9 extends h07 implements pf9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public of9 l;
    public final uf9 n;
    public int j = -1;
    public int m = -1;

    public sf9(uf9 uf9Var, String str) {
        this.n = uf9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(of9 of9Var) {
        rf9 rf9Var = new rf9(this);
        this.l = of9Var;
        int i = of9Var.e;
        of9Var.e = i + 1;
        int i2 = of9Var.d;
        of9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        of9Var.b(11, i2, i, null, bundle);
        of9Var.n.put(i2, rf9Var);
        this.m = i;
        if (this.i) {
            of9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                of9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                of9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        of9 of9Var = this.l;
        if (of9Var != null) {
            int i = this.m;
            int i2 = of9Var.d;
            of9Var.d = i2 + 1;
            of9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        uf9 uf9Var = this.n;
        uf9Var.w.remove(this);
        c();
        uf9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        of9 of9Var = this.l;
        if (of9Var != null) {
            of9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        of9 of9Var = this.l;
        if (of9Var != null) {
            of9Var.c(this.m, i);
            return;
        }
        this.j = i;
        this.k = 0;
    }

    @Override
    public final void g() {
        h(0);
    }

    @Override
    public final void h(int i) {
        this.i = false;
        of9 of9Var = this.l;
        if (of9Var != null) {
            int i2 = this.m;
            Bundle j = wx6.j(i, "unselectReason");
            int i3 = of9Var.d;
            of9Var.d = i3 + 1;
            of9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        of9 of9Var = this.l;
        if (of9Var != null) {
            of9Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override
    public final String j() {
        return this.g;
    }

    @Override
    public final String k() {
        return this.h;
    }

    @Override
    public final void m(String str) {
        of9 of9Var = this.l;
        if (of9Var != null) {
            int i = this.m;
            of9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = of9Var.d;
            of9Var.d = i2 + 1;
            of9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        of9 of9Var = this.l;
        if (of9Var != null) {
            int i = this.m;
            of9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = of9Var.d;
            of9Var.d = i2 + 1;
            of9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        of9 of9Var = this.l;
        if (of9Var != null) {
            int i = this.m;
            of9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = of9Var.d;
            of9Var.d = i2 + 1;
            of9Var.b(14, i2, i, null, bundle);
        }
    }
}
