package defpackage;

import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;
public abstract class vb9 {
    public final wb9 a = new Observable();
    public boolean b = false;

    public void B(xb9 xb9Var) {
        this.a.registerObserver(xb9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            une.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final rc9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = b8f.a;
            Trace.beginSection("RV CreateView");
            rc9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = b8f.a;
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

    public void w(rc9 rc9Var, int i, List list) {
        t(rc9Var, i);
    }

    public rc9 x(ViewGroup viewGroup, int i) {
        o18 o18Var = new o18(viewGroup.getContext());
        o18Var.setLayoutParams(new dc9(-1, -2));
        return new rc9(o18Var);
    }

    public void A(rc9 rc9Var) {
    }

    public void y(rc9 rc9Var) {
    }

    public void z(rc9 rc9Var) {
    }

    public void t(rc9 rc9Var, int i) {
    }
}
