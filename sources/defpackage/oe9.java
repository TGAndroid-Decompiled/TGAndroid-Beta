package defpackage;

import android.os.Bundle;
public final class oe9 extends xz6 implements ke9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public je9 f;
    public int g;
    public final pe9 h;

    public oe9(pe9 pe9Var, String str, String str2) {
        this.h = pe9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(je9 je9Var) {
        this.f = je9Var;
        int i = je9Var.e;
        je9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = je9Var.d;
        je9Var.d = i2 + 1;
        je9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            je9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                je9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                je9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        je9 je9Var = this.f;
        if (je9Var != null) {
            int i = this.g;
            int i2 = je9Var.d;
            je9Var.d = i2 + 1;
            je9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        pe9 pe9Var = this.h;
        pe9Var.w.remove(this);
        c();
        pe9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        je9 je9Var = this.f;
        if (je9Var != null) {
            je9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        je9 je9Var = this.f;
        if (je9Var != null) {
            je9Var.c(this.g, i);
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
        je9 je9Var = this.f;
        if (je9Var != null) {
            int i2 = this.g;
            Bundle j = ny6.j(i, "unselectReason");
            int i3 = je9Var.d;
            je9Var.d = i3 + 1;
            je9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        je9 je9Var = this.f;
        if (je9Var != null) {
            je9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
