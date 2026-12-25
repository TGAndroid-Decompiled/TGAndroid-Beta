package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class tp9 extends u87 implements qp9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public pp9 l;
    public final vp9 n;
    public int j = -1;
    public int m = -1;

    public tp9(vp9 vp9Var, String str) {
        this.n = vp9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(pp9 pp9Var) {
        sp9 sp9Var = new sp9(this);
        this.l = pp9Var;
        int i = pp9Var.e;
        pp9Var.e = i + 1;
        int i2 = pp9Var.d;
        pp9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        pp9Var.b(11, i2, i, null, bundle);
        pp9Var.n.put(i2, sp9Var);
        this.m = i;
        if (this.i) {
            pp9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                pp9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                pp9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            int i = this.m;
            int i2 = pp9Var.d;
            pp9Var.d = i2 + 1;
            pp9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        vp9 vp9Var = this.n;
        vp9Var.w.remove(this);
        c();
        vp9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            pp9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            pp9Var.c(this.m, i);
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
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            int i2 = this.m;
            Bundle i3 = hd9.i(i, "unselectReason");
            int i4 = pp9Var.d;
            pp9Var.d = i4 + 1;
            pp9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            pp9Var.d(this.m, i);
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
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            int i = this.m;
            pp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = pp9Var.d;
            pp9Var.d = i2 + 1;
            pp9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            int i = this.m;
            pp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = pp9Var.d;
            pp9Var.d = i2 + 1;
            pp9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        pp9 pp9Var = this.l;
        if (pp9Var != null) {
            int i = this.m;
            pp9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = pp9Var.d;
            pp9Var.d = i2 + 1;
            pp9Var.b(14, i2, i, null, bundle);
        }
    }
}
