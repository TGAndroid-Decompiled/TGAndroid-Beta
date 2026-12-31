package defpackage;

import android.os.Bundle;
public final class rd9 extends pz6 implements nd9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public md9 f;
    public int g;
    public final sd9 h;

    public rd9(sd9 sd9Var, String str, String str2) {
        this.h = sd9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(md9 md9Var) {
        this.f = md9Var;
        int i = md9Var.e;
        md9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = md9Var.d;
        md9Var.d = i2 + 1;
        md9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            md9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                md9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                md9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        md9 md9Var = this.f;
        if (md9Var != null) {
            int i = this.g;
            int i2 = md9Var.d;
            md9Var.d = i2 + 1;
            md9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        sd9 sd9Var = this.h;
        sd9Var.w.remove(this);
        c();
        sd9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        md9 md9Var = this.f;
        if (md9Var != null) {
            md9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        md9 md9Var = this.f;
        if (md9Var != null) {
            md9Var.c(this.g, i);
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
        md9 md9Var = this.f;
        if (md9Var != null) {
            int i2 = this.g;
            Bundle h = dd8.h(i, "unselectReason");
            int i3 = md9Var.d;
            md9Var.d = i3 + 1;
            md9Var.b(6, i3, i2, null, h);
        }
    }

    @Override
    public final void i(int i) {
        md9 md9Var = this.f;
        if (md9Var != null) {
            md9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
