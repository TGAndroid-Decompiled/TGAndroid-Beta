package defpackage;

import android.os.Bundle;
public final class up9 extends v87 implements qp9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public pp9 f;
    public int g;
    public final vp9 h;

    public up9(vp9 vp9Var, String str, String str2) {
        this.h = vp9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(pp9 pp9Var) {
        this.f = pp9Var;
        int i = pp9Var.e;
        pp9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = pp9Var.d;
        pp9Var.d = i2 + 1;
        pp9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            pp9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                pp9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                pp9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        pp9 pp9Var = this.f;
        if (pp9Var != null) {
            int i = this.g;
            int i2 = pp9Var.d;
            pp9Var.d = i2 + 1;
            pp9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        vp9 vp9Var = this.h;
        vp9Var.w.remove(this);
        c();
        vp9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        pp9 pp9Var = this.f;
        if (pp9Var != null) {
            pp9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        pp9 pp9Var = this.f;
        if (pp9Var != null) {
            pp9Var.c(this.g, i);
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
        pp9 pp9Var = this.f;
        if (pp9Var != null) {
            int i2 = this.g;
            Bundle i3 = hd9.i(i, "unselectReason");
            int i4 = pp9Var.d;
            pp9Var.d = i4 + 1;
            pp9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        pp9 pp9Var = this.f;
        if (pp9Var != null) {
            pp9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
