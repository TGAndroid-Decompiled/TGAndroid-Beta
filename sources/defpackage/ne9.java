package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class ne9 extends wz6 implements ke9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public je9 l;
    public final pe9 n;
    public int j = -1;
    public int m = -1;

    public ne9(pe9 pe9Var, String str) {
        this.n = pe9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(je9 je9Var) {
        me9 me9Var = new me9(this);
        this.l = je9Var;
        int i = je9Var.e;
        je9Var.e = i + 1;
        int i2 = je9Var.d;
        je9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        je9Var.b(11, i2, i, null, bundle);
        je9Var.n.put(i2, me9Var);
        this.m = i;
        if (this.i) {
            je9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                je9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                je9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        je9 je9Var = this.l;
        if (je9Var != null) {
            int i = this.m;
            int i2 = je9Var.d;
            je9Var.d = i2 + 1;
            je9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        pe9 pe9Var = this.n;
        pe9Var.w.remove(this);
        c();
        pe9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        je9 je9Var = this.l;
        if (je9Var != null) {
            je9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        je9 je9Var = this.l;
        if (je9Var != null) {
            je9Var.c(this.m, i);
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
        je9 je9Var = this.l;
        if (je9Var != null) {
            int i2 = this.m;
            Bundle j = ny6.j(i, "unselectReason");
            int i3 = je9Var.d;
            je9Var.d = i3 + 1;
            je9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        je9 je9Var = this.l;
        if (je9Var != null) {
            je9Var.d(this.m, i);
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
        je9 je9Var = this.l;
        if (je9Var != null) {
            int i = this.m;
            je9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = je9Var.d;
            je9Var.d = i2 + 1;
            je9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        je9 je9Var = this.l;
        if (je9Var != null) {
            int i = this.m;
            je9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = je9Var.d;
            je9Var.d = i2 + 1;
            je9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        je9 je9Var = this.l;
        if (je9Var != null) {
            int i = this.m;
            je9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = je9Var.d;
            je9Var.d = i2 + 1;
            je9Var.b(14, i2, i, null, bundle);
        }
    }
}
