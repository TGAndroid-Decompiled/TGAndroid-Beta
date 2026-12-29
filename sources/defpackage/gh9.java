package defpackage;

import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;
public abstract class gh9 {
    public final hh9 a = new Observable();
    public boolean b = false;

    public void B(ih9 ih9Var) {
        this.a.registerObserver(ih9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            rfe.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final ci9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = tze.a;
            Trace.beginSection("RV CreateView");
            ci9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = tze.a;
            Trace.endSection();
            throw th;
        }
    }

    public int b() {
        return 5;
    }

    public long c(int i) {
        return -1L;
    }

    public int d(int i) {
        return 0;
    }

    public int e() {
        return b();
    }

    public void f() {
        this.a.b();
    }

    public void g(int i) {
        this.a.d(i, 1, null);
    }

    public final void h(int i, Object obj) {
        this.a.d(i, 1, obj);
    }

    public void i(int i) {
        this.a.e(i, 1);
    }

    public void j(int i, int i2) {
        this.a.c(i, i2);
    }

    public void m(int i, int i2) {
        this.a.d(i, i2, null);
    }

    public void n(int i, int i2, Object obj) {
        this.a.d(i, i2, obj);
    }

    public void p(int i, int i2) {
        this.a.e(i, i2);
    }

    public void q(int i, int i2) {
        this.a.f(i, i2);
    }

    public void s(int i) {
        this.a.f(i, 1);
    }

    public void w(ci9 ci9Var, int i, List list) {
        t(ci9Var, i);
    }

    public ci9 x(ViewGroup viewGroup, int i) {
        y58 y58Var = new y58(viewGroup.getContext());
        y58Var.setLayoutParams(new oh9(-1, -2));
        return new ci9(y58Var);
    }

    public void A(ci9 ci9Var) {
    }

    public void y(ci9 ci9Var) {
    }

    public void z(ci9 ci9Var) {
    }

    public void t(ci9 ci9Var, int i) {
    }
}
