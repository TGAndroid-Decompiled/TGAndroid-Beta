package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
public final class aj9 extends l37 implements xi9 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public wi9 l;
    public final cj9 n;
    public int j = -1;
    public int m = -1;

    public aj9(cj9 cj9Var, String str) {
        this.n = cj9Var;
        this.f = str;
    }

    @Override
    public final int a() {
        return this.m;
    }

    @Override
    public final void b(wi9 wi9Var) {
        zi9 zi9Var = new zi9(this);
        this.l = wi9Var;
        int i = wi9Var.e;
        wi9Var.e = i + 1;
        int i2 = wi9Var.d;
        wi9Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        wi9Var.b(11, i2, i, null, bundle);
        wi9Var.n.put(i2, zi9Var);
        this.m = i;
        if (this.i) {
            wi9Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                wi9Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                wi9Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override
    public final void c() {
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            int i = this.m;
            int i2 = wi9Var.d;
            wi9Var.d = i2 + 1;
            wi9Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override
    public final void d() {
        cj9 cj9Var = this.n;
        cj9Var.w.remove(this);
        c();
        cj9Var.r();
    }

    @Override
    public final void e() {
        this.i = true;
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            wi9Var.a(this.m);
        }
    }

    @Override
    public final void f(int i) {
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            wi9Var.c(this.m, i);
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
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            int i2 = this.m;
            Bundle i3 = y69.i(i, "unselectReason");
            int i4 = wi9Var.d;
            wi9Var.d = i4 + 1;
            wi9Var.b(6, i4, i2, null, i3);
        }
    }

    @Override
    public final void i(int i) {
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            wi9Var.d(this.m, i);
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
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            int i = this.m;
            wi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wi9Var.d;
            wi9Var.d = i2 + 1;
            wi9Var.b(12, i2, i, null, bundle);
        }
    }

    @Override
    public final void n(String str) {
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            int i = this.m;
            wi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wi9Var.d;
            wi9Var.d = i2 + 1;
            wi9Var.b(13, i2, i, null, bundle);
        }
    }

    @Override
    public final void o(List list) {
        wi9 wi9Var = this.l;
        if (wi9Var != null) {
            int i = this.m;
            wi9Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = wi9Var.d;
            wi9Var.d = i2 + 1;
            wi9Var.b(14, i2, i, null, bundle);
        }
    }
}
