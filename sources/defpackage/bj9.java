package defpackage;

import android.os.Bundle;
public final class bj9 extends m37 implements xi9 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public wi9 f;
    public int g;
    public final cj9 h;

    public bj9(cj9 cj9Var, String str, String str2) {
        this.h = cj9Var;
        this.a = str;
        this.b = str2;
    }

    @Override
    public final int a() {
        return this.g;
    }

    @Override
    public final void b(wi9 wi9Var) {
        this.f = wi9Var;
        int i = wi9Var.e;
        wi9Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = wi9Var.d;
        wi9Var.d = i2 + 1;
        wi9Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            wi9Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                wi9Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                wi9Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override
    public final void c() {
        wi9 wi9Var = this.f;
        if (wi9Var != null) {
            int i = this.g;
            int i2 = wi9Var.d;
            wi9Var.d = i2 + 1;
            wi9Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override
    public final void d() {
        cj9 cj9Var = this.h;
        cj9Var.w.remove(this);
        c();
        cj9Var.r();
    }

    @Override
    public final void e() {
        this.c = true;
        wi9 wi9Var = this.f;
        if (wi9Var != null) {
            wi9Var.a(this.g);
        }
    }

    @Override
    public final void f(int i) {
        wi9 wi9Var = this.f;
        if (wi9Var != null) {
            wi9Var.c(this.g, i);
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
        wi9 wi9Var = this.f;
        if (wi9Var != null) {
            int i2 = this.g;
            Bundle i3 = y69.i(i, "unselectReason");
            int i4 = wi9Var.d;
            wi9Var.d = i4 + 1;
            wi9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        wi9 wi9Var = this.f;
        if (wi9Var != null) {
            wi9Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
