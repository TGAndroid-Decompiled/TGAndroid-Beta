package defpackage;

import android.os.Bundle;
public final class gi9 extends h27 implements ci9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public bi9 f;
    public int g;
    public final hi9 h;

    public gi9(hi9 hi9Var, String str, String str2) {
        this.h = hi9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(bi9 bi9Var) {
        this.f = bi9Var;
        int i = bi9Var.e;
        bi9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = bi9Var.d;
        bi9Var.d = i2 + 1;
        bi9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            bi9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                bi9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                bi9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        bi9 bi9Var = this.f;
        if (bi9Var != null) {
            int i = this.g;
            int i2 = bi9Var.d;
            bi9Var.d = i2 + 1;
            bi9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        hi9 hi9Var = this.h;
        hi9Var.w.remove(this);
        c();
        hi9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        bi9 bi9Var = this.f;
        if (bi9Var != null) {
            bi9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        bi9 bi9Var = this.f;
        if (bi9Var != null) {
            bi9Var.c(this.g, i);
            return;
        }
        this.d = i;
        this.e = 0;
    }

    @Override
    public final void g() {
        h(0);
    }

    @Override
    public final void h(int i) {
        this.c = false;
        bi9 bi9Var = this.f;
        if (bi9Var != null) {
            int i2 = this.g;
            Bundle j = g37.j(i, "unselectReason");
            int i3 = bi9Var.d;
            bi9Var.d = i3 + 1;
            bi9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        bi9 bi9Var = this.f;
        if (bi9Var != null) {
            bi9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
