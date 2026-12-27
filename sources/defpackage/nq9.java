package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class nq9 extends c97 implements kq9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public jq9 l;
    public final pq9 n;
    public int j = -1;
    public int m = -1;

    public nq9(pq9 pq9Var, String str) {
        this.n = pq9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(jq9 jq9Var) {
        mq9 mq9Var = new mq9(this);
        this.l = jq9Var;
        int i = jq9Var.e;
        jq9Var.e = i + 1;
        int i2 = jq9Var.d;
        jq9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        jq9Var.b(11, i2, i, null, bundle);
        jq9Var.n.put(i2, mq9Var);
        this.m = i;
        if (this.i) {
            jq9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                jq9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                jq9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            int i = this.m;
            int i2 = jq9Var.d;
            jq9Var.d = i2 + 1;
            jq9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        pq9 pq9Var = this.n;
        pq9Var.w.remove(this);
        c();
        pq9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            jq9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            jq9Var.c(this.m, i);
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
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            int i2 = this.m;
            Bundle i3 = de9.i(i, "unselectReason");
            int i4 = jq9Var.d;
            jq9Var.d = i4 + 1;
            jq9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            jq9Var.d(this.m, i);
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
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            int i = this.m;
            jq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = jq9Var.d;
            jq9Var.d = i2 + 1;
            jq9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            int i = this.m;
            jq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = jq9Var.d;
            jq9Var.d = i2 + 1;
            jq9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        jq9 jq9Var = this.l;
        if (jq9Var != null) {
            int i = this.m;
            jq9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = jq9Var.d;
            jq9Var.d = i2 + 1;
            jq9Var.b(14, i2, i, null, bundle);
        }
    }
}
