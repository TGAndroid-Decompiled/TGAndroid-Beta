package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class qd9 extends oz6 implements nd9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public md9 l;
    public final sd9 n;
    public int j = -1;
    public int m = -1;

    public qd9(sd9 sd9Var, String str) {
        this.n = sd9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(md9 md9Var) {
        pd9 pd9Var = new pd9(this);
        this.l = md9Var;
        int i = md9Var.e;
        md9Var.e = i + 1;
        int i2 = md9Var.d;
        md9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        md9Var.b(11, i2, i, null, bundle);
        md9Var.n.put(i2, pd9Var);
        this.m = i;
        if (this.i) {
            md9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                md9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                md9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        md9 md9Var = this.l;
        if (md9Var != null) {
            int i = this.m;
            int i2 = md9Var.d;
            md9Var.d = i2 + 1;
            md9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        sd9 sd9Var = this.n;
        sd9Var.w.remove(this);
        c();
        sd9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        md9 md9Var = this.l;
        if (md9Var != null) {
            md9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        md9 md9Var = this.l;
        if (md9Var != null) {
            md9Var.c(this.m, i);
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
        md9 md9Var = this.l;
        if (md9Var != null) {
            int i2 = this.m;
            Bundle h = dd8.h(i, "unselectReason");
            int i3 = md9Var.d;
            md9Var.d = i3 + 1;
            md9Var.b(6, i3, i2, null, h);
        }
    }

    @Override
    public final void i(int i) {
        md9 md9Var = this.l;
        if (md9Var != null) {
            md9Var.d(this.m, i);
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
        md9 md9Var = this.l;
        if (md9Var != null) {
            int i = this.m;
            md9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = md9Var.d;
            md9Var.d = i2 + 1;
            md9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        md9 md9Var = this.l;
        if (md9Var != null) {
            int i = this.m;
            md9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = md9Var.d;
            md9Var.d = i2 + 1;
            md9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        md9 md9Var = this.l;
        if (md9Var != null) {
            int i = this.m;
            md9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = md9Var.d;
            md9Var.d = i2 + 1;
            md9Var.b(14, i2, i, null, bundle);
        }
    }
}
