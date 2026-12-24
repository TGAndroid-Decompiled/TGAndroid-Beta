package defpackage;

import android.os.Bundle;
public final class uq9 extends k97 implements qq9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public pq9 f;
    public int g;
    public final vq9 h;

    public uq9(vq9 vq9Var, String str, String str2) {
        this.h = vq9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(pq9 pq9Var) {
        this.f = pq9Var;
        int i = pq9Var.e;
        pq9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = pq9Var.d;
        pq9Var.d = i2 + 1;
        pq9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            pq9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                pq9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                pq9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        pq9 pq9Var = this.f;
        if (pq9Var != null) {
            int i = this.g;
            int i2 = pq9Var.d;
            pq9Var.d = i2 + 1;
            pq9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        vq9 vq9Var = this.h;
        vq9Var.w.remove(this);
        c();
        vq9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        pq9 pq9Var = this.f;
        if (pq9Var != null) {
            pq9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        pq9 pq9Var = this.f;
        if (pq9Var != null) {
            pq9Var.c(this.g, i);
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
        pq9 pq9Var = this.f;
        if (pq9Var != null) {
            int i2 = this.g;
            Bundle i3 = dg9.i(i, "unselectReason");
            int i4 = pq9Var.d;
            pq9Var.d = i4 + 1;
            pq9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        pq9 pq9Var = this.f;
        if (pq9Var != null) {
            pq9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
