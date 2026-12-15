package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class fi9 extends g27 implements ci9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public bi9 l;
    public final hi9 n;
    public int j = -1;
    public int m = -1;

    public fi9(hi9 hi9Var, String str) {
        this.n = hi9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(bi9 bi9Var) {
        ei9 ei9Var = new ei9(this);
        this.l = bi9Var;
        int i = bi9Var.e;
        bi9Var.e = i + 1;
        int i2 = bi9Var.d;
        bi9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        bi9Var.b(11, i2, i, null, bundle);
        bi9Var.n.put(i2, ei9Var);
        this.m = i;
        if (this.i) {
            bi9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                bi9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                bi9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            int i = this.m;
            int i2 = bi9Var.d;
            bi9Var.d = i2 + 1;
            bi9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        hi9 hi9Var = this.n;
        hi9Var.w.remove(this);
        c();
        hi9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            bi9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            bi9Var.c(this.m, i);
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
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            int i2 = this.m;
            Bundle j = g37.j(i, "unselectReason");
            int i3 = bi9Var.d;
            bi9Var.d = i3 + 1;
            bi9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            bi9Var.d(this.m, i);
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
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            int i = this.m;
            bi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = bi9Var.d;
            bi9Var.d = i2 + 1;
            bi9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            int i = this.m;
            bi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = bi9Var.d;
            bi9Var.d = i2 + 1;
            bi9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        bi9 bi9Var = this.l;
        if (bi9Var != null) {
            int i = this.m;
            bi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = bi9Var.d;
            bi9Var.d = i2 + 1;
            bi9Var.b(14, i2, i, null, bundle);
        }
    }
}
