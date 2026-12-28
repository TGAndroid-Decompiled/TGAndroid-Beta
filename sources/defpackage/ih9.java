package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class ih9 extends e27 implements fh9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public eh9 l;
    public final kh9 n;
    public int j = -1;
    public int m = -1;

    public ih9(kh9 kh9Var, String str) {
        this.n = kh9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(eh9 eh9Var) {
        hh9 hh9Var = new hh9(this);
        this.l = eh9Var;
        int i = eh9Var.e;
        eh9Var.e = i + 1;
        int i2 = eh9Var.d;
        eh9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        eh9Var.b(11, i2, i, null, bundle);
        eh9Var.n.put(i2, hh9Var);
        this.m = i;
        if (this.i) {
            eh9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                eh9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                eh9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            int i = this.m;
            int i2 = eh9Var.d;
            eh9Var.d = i2 + 1;
            eh9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        kh9 kh9Var = this.n;
        kh9Var.w.remove(this);
        c();
        kh9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            eh9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            eh9Var.c(this.m, i);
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
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            int i2 = this.m;
            Bundle i3 = g59.i(i, "unselectReason");
            int i4 = eh9Var.d;
            eh9Var.d = i4 + 1;
            eh9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            eh9Var.d(this.m, i);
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
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            int i = this.m;
            eh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = eh9Var.d;
            eh9Var.d = i2 + 1;
            eh9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            int i = this.m;
            eh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = eh9Var.d;
            eh9Var.d = i2 + 1;
            eh9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        eh9 eh9Var = this.l;
        if (eh9Var != null) {
            int i = this.m;
            eh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = eh9Var.d;
            eh9Var.d = i2 + 1;
            eh9Var.b(14, i2, i, null, bundle);
        }
    }
}
