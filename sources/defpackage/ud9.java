package defpackage;

import android.os.Bundle;
public final class ud9 extends dz6 implements qd9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public pd9 f;
    public int g;
    public final vd9 h;

    public ud9(vd9 vd9Var, String str, String str2) {
        this.h = vd9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(pd9 pd9Var) {
        this.f = pd9Var;
        int i = pd9Var.e;
        pd9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = pd9Var.d;
        pd9Var.d = i2 + 1;
        pd9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            pd9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                pd9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                pd9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        pd9 pd9Var = this.f;
        if (pd9Var != null) {
            int i = this.g;
            int i2 = pd9Var.d;
            pd9Var.d = i2 + 1;
            pd9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        vd9 vd9Var = this.h;
        vd9Var.w.remove(this);
        c();
        vd9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        pd9 pd9Var = this.f;
        if (pd9Var != null) {
            pd9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        pd9 pd9Var = this.f;
        if (pd9Var != null) {
            pd9Var.c(this.g, i);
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
        pd9 pd9Var = this.f;
        if (pd9Var != null) {
            int i2 = this.g;
            Bundle j = rw6.j(i, "unselectReason");
            int i3 = pd9Var.d;
            pd9Var.d = i3 + 1;
            pd9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        pd9 pd9Var = this.f;
        if (pd9Var != null) {
            pd9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
