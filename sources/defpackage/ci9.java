package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class ci9 extends d27 implements zh9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public yh9 l;
    public final ei9 n;
    public int j = -1;
    public int m = -1;

    public ci9(ei9 ei9Var, String str) {
        this.n = ei9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(yh9 yh9Var) {
        bi9 bi9Var = new bi9(this);
        this.l = yh9Var;
        int i = yh9Var.e;
        yh9Var.e = i + 1;
        int i2 = yh9Var.d;
        yh9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        yh9Var.b(11, i2, i, null, bundle);
        yh9Var.n.put(i2, bi9Var);
        this.m = i;
        if (this.i) {
            yh9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                yh9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                yh9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            int i = this.m;
            int i2 = yh9Var.d;
            yh9Var.d = i2 + 1;
            yh9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        ei9 ei9Var = this.n;
        ei9Var.w.remove(this);
        c();
        ei9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            yh9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            yh9Var.c(this.m, i);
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
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            int i2 = this.m;
            Bundle j = d37.j(i, "unselectReason");
            int i3 = yh9Var.d;
            yh9Var.d = i3 + 1;
            yh9Var.b(6, i3, i2, null, j);
        }
    }

    @Override
    public final void i(int i) {
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            yh9Var.d(this.m, i);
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
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            int i = this.m;
            yh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = yh9Var.d;
            yh9Var.d = i2 + 1;
            yh9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            int i = this.m;
            yh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = yh9Var.d;
            yh9Var.d = i2 + 1;
            yh9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        yh9 yh9Var = this.l;
        if (yh9Var != null) {
            int i = this.m;
            yh9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = yh9Var.d;
            yh9Var.d = i2 + 1;
            yh9Var.b(14, i2, i, null, bundle);
        }
    }
}
