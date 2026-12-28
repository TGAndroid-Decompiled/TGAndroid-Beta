package defpackage;

import android.os.Bundle;
public final class jh9 extends f27 implements fh9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public eh9 f;
    public int g;
    public final kh9 h;

    public jh9(kh9 kh9Var, String str, String str2) {
        this.h = kh9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(eh9 eh9Var) {
        this.f = eh9Var;
        int i = eh9Var.e;
        eh9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = eh9Var.d;
        eh9Var.d = i2 + 1;
        eh9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            eh9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                eh9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                eh9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        eh9 eh9Var = this.f;
        if (eh9Var != null) {
            int i = this.g;
            int i2 = eh9Var.d;
            eh9Var.d = i2 + 1;
            eh9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        kh9 kh9Var = this.h;
        kh9Var.w.remove(this);
        c();
        kh9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        eh9 eh9Var = this.f;
        if (eh9Var != null) {
            eh9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        eh9 eh9Var = this.f;
        if (eh9Var != null) {
            eh9Var.c(this.g, i);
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
        eh9 eh9Var = this.f;
        if (eh9Var != null) {
            int i2 = this.g;
            Bundle i3 = g59.i(i, "unselectReason");
            int i4 = eh9Var.d;
            eh9Var.d = i4 + 1;
            eh9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        eh9 eh9Var = this.f;
        if (eh9Var != null) {
            eh9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
