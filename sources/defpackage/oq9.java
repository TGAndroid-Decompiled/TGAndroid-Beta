package defpackage;

import android.os.Bundle;
public final class oq9 extends d97 implements kq9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public jq9 f;
    public int g;
    public final pq9 h;

    public oq9(pq9 pq9Var, String str, String str2) {
        this.h = pq9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(jq9 jq9Var) {
        this.f = jq9Var;
        int i = jq9Var.e;
        jq9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = jq9Var.d;
        jq9Var.d = i2 + 1;
        jq9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            jq9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                jq9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                jq9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        jq9 jq9Var = this.f;
        if (jq9Var != null) {
            int i = this.g;
            int i2 = jq9Var.d;
            jq9Var.d = i2 + 1;
            jq9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        pq9 pq9Var = this.h;
        pq9Var.w.remove(this);
        c();
        pq9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        jq9 jq9Var = this.f;
        if (jq9Var != null) {
            jq9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        jq9 jq9Var = this.f;
        if (jq9Var != null) {
            jq9Var.c(this.g, i);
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
        jq9 jq9Var = this.f;
        if (jq9Var != null) {
            int i2 = this.g;
            Bundle i3 = de9.i(i, "unselectReason");
            int i4 = jq9Var.d;
            jq9Var.d = i4 + 1;
            jq9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        jq9 jq9Var = this.f;
        if (jq9Var != null) {
            jq9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
