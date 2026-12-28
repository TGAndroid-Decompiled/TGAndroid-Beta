package defpackage;

import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;
public abstract class of9 {
    public final pf9 a = new Observable();
    public boolean b = false;

    public void B(qf9 qf9Var) {
        this.a.registerObserver(qf9Var);
    }

    public final void C(boolean z) {
        if (!this.a.a()) {
            this.b = z;
        } else {
            vce.b("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
    }

    public final kg9 a(ViewGroup viewGroup, int i) {
        try {
            int i2 = pwe.a;
            Trace.beginSection("RV CreateView");
            kg9 x = x(viewGroup, i);
            if (x.a.getParent() == null) {
                x.f = i;
                Trace.endSection();
                return x;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = pwe.a;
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

    public void w(kg9 kg9Var, int i, List list) {
        t(kg9Var, i);
    }

    public kg9 x(ViewGroup viewGroup, int i) {
        f48 f48Var = new f48(viewGroup.getContext());
        f48Var.setLayoutParams(new wf9(-1, -2));
        return new kg9(f48Var);
    }

    public void A(kg9 kg9Var) {
    }

    public void y(kg9 kg9Var) {
    }

    public void z(kg9 kg9Var) {
    }

    public void t(kg9 kg9Var, int i) {
    }
}
