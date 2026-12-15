package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class di9 extends e27 implements ai9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public zh9 l;
    public final fi9 n;
    public int j = -1;
    public int m = -1;

    public di9(fi9 fi9Var, String str) {
        this.n = fi9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(zh9 zh9Var) {
        ci9 ci9Var = new ci9(this);
        this.l = zh9Var;
        int i = zh9Var.e;
        zh9Var.e = i + 1;
        int i2 = zh9Var.d;
        zh9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        zh9Var.b(11, i2, i, null, bundle);
        zh9Var.n.put(i2, ci9Var);
        this.m = i;
        if (this.i) {
            zh9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                zh9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                zh9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            int i = this.m;
            int i2 = zh9Var.d;
            zh9Var.d = i2 + 1;
            zh9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        fi9 fi9Var = this.n;
        fi9Var.w.remove(this);
        c();
        fi9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            zh9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            zh9Var.c(this.m, i);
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
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            int i2 = this.m;
            Bundle j = e37.j(i, "unselectReason");
            int i3 = zh9Var.d;
            zh9Var.d = i3 + 1;
            zh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            zh9Var.d(this.m, i);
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
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            int i = this.m;
            zh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = zh9Var.d;
            zh9Var.d = i2 + 1;
            zh9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            int i = this.m;
            zh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = zh9Var.d;
            zh9Var.d = i2 + 1;
            zh9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        zh9 zh9Var = this.l;
        if (zh9Var != null) {
            int i = this.m;
            zh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = zh9Var.d;
            zh9Var.d = i2 + 1;
            zh9Var.b(14, i2, i, null, bundle);
        }
    }
}
