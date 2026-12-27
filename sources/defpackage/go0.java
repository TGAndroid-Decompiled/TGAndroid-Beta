package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class go0 {
    public final wa5 a;
    public final wa5 b;
    public final wa5 c;
    public int d;
    public int e;
    public bq9 f;
    public bq9 g;
    public ipe h;
    public ViewGroup i;
    public ea5 j;
    public boolean k;

    public go0(wa5 wa5Var, wa5 wa5Var2, wa5 wa5Var3) {
        this.a = wa5Var;
        this.b = wa5Var2;
        this.c = wa5Var3;
    }

    public final eo0 a(View view) {
        return c(view, null, false);
    }

    public final eo0 b(View view, wn0 wn0Var) {
        return c(view, wn0Var, false);
    }

    public eo0 c(View view, wn0 wn0Var, boolean z) {
        eo0 eo0Var;
        wa5 wa5Var = this.c;
        wa5 wa5Var2 = this.a;
        wa5 wa5Var3 = this.b;
        if (wa5Var2 == wa5Var3 && wa5Var3 == wa5Var) {
            if (wa5Var2 instanceof fo0) {
                eo0Var = ((fo0) wa5Var2).b();
            } else {
                eo0Var = new eo0(wa5Var2, wa5Var2, wa5Var2);
            }
        } else {
            eo0 eo0Var2 = new eo0(wa5Var2, wa5Var3, wa5Var);
            if (wa5Var2 instanceof fo0) {
                ((fo0) wa5Var2).c(eo0Var2);
            }
            if (wa5Var3 != wa5Var2 && (wa5Var3 instanceof fo0)) {
                ((fo0) wa5Var3).c(eo0Var2);
            }
            if (wa5Var != wa5Var2 && wa5Var != wa5Var3 && (wa5Var instanceof fo0)) {
                ((fo0) wa5Var).c(eo0Var2);
            }
            eo0Var = eo0Var2;
        }
        if (this.k && !eo0Var.b0) {
            eo0Var.b0 = true;
            eo0Var.e0 = true;
        }
        eo0Var.q(wn0Var);
        int i = this.d;
        int i2 = this.e;
        eo0Var.O = i;
        eo0Var.P = i2;
        bq9 bq9Var = this.g;
        if (bq9Var != null && view != null) {
            bq9Var.add(view);
        }
        ea5 ea5Var = this.j;
        if (ea5Var != null && view != null) {
            ea5Var.c.add(new da5(view, eo0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(eo0Var, new WeakReference(view), (byte) 17), z);
        }
        bq9 bq9Var2 = this.f;
        if (bq9Var2 != null) {
            bq9Var2.add(eo0Var);
        }
        return eo0Var;
    }

    public final void d() {
        bq9 bq9Var = this.g;
        if (bq9Var != null) {
            Iterator it = bq9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(ipe ipeVar, ViewGroup viewGroup) {
        this.h = ipeVar;
        this.i = viewGroup;
    }
}
