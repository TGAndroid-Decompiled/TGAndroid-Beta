package defpackage;

import android.os.Bundle;
public final class bk9 extends k37 implements xj9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public wj9 f;
    public int g;
    public final ck9 h;

    public bk9(ck9 ck9Var, String str, String str2) {
        this.h = ck9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(wj9 wj9Var) {
        this.f = wj9Var;
        int i = wj9Var.e;
        wj9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = wj9Var.d;
        wj9Var.d = i2 + 1;
        wj9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            wj9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                wj9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                wj9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        wj9 wj9Var = this.f;
        if (wj9Var != null) {
            int i = this.g;
            int i2 = wj9Var.d;
            wj9Var.d = i2 + 1;
            wj9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        ck9 ck9Var = this.h;
        ck9Var.w.remove(this);
        c();
        ck9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        wj9 wj9Var = this.f;
        if (wj9Var != null) {
            wj9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        wj9 wj9Var = this.f;
        if (wj9Var != null) {
            wj9Var.c(this.g, i);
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
        wj9 wj9Var = this.f;
        if (wj9Var != null) {
            int i2 = this.g;
            Bundle j = j47.j(i, "unselectReason");
            int i3 = wj9Var.d;
            wj9Var.d = i3 + 1;
            wj9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        wj9 wj9Var = this.f;
        if (wj9Var != null) {
            wj9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
