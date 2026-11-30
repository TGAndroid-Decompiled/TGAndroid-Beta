package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class ll0 {
    public final j05 a;
    public final j05 b;
    public final j05 c;
    public int d;
    public int e;
    public za9 f;
    public za9 g;
    public plc h;
    public ViewGroup i;
    public sz4 j;
    public boolean k;

    public ll0(j05 j05Var, j05 j05Var2, j05 j05Var3) {
        this.a = j05Var;
        this.b = j05Var2;
        this.c = j05Var3;
    }

    public final jl0 a(View view) {
        return c(view, null, false);
    }

    public final jl0 b(View view, bl0 bl0Var) {
        return c(view, bl0Var, false);
    }

    public jl0 c(View view, bl0 bl0Var, boolean z) {
        jl0 jl0Var;
        j05 j05Var = this.c;
        j05 j05Var2 = this.a;
        j05 j05Var3 = this.b;
        if (j05Var2 == j05Var3 && j05Var3 == j05Var) {
            if (j05Var2 instanceof kl0) {
                jl0Var = ((kl0) j05Var2).b();
            } else {
                jl0Var = new jl0(j05Var2, j05Var2, j05Var2);
            }
        } else {
            jl0 jl0Var2 = new jl0(j05Var2, j05Var3, j05Var);
            if (j05Var2 instanceof kl0) {
                ((kl0) j05Var2).c(jl0Var2);
            }
            if (j05Var3 != j05Var2 && (j05Var3 instanceof kl0)) {
                ((kl0) j05Var3).c(jl0Var2);
            }
            if (j05Var != j05Var2 && j05Var != j05Var3 && (j05Var instanceof kl0)) {
                ((kl0) j05Var).c(jl0Var2);
            }
            jl0Var = jl0Var2;
        }
        if (this.k && !jl0Var.Y) {
            jl0Var.Y = true;
            jl0Var.b0 = true;
        }
        jl0Var.q(bl0Var);
        int i = this.d;
        int i2 = this.e;
        jl0Var.L = i;
        jl0Var.M = i2;
        za9 za9Var = this.g;
        if (za9Var != null && view != null) {
            za9Var.add(view);
        }
        sz4 sz4Var = this.j;
        if (sz4Var != null && view != null) {
            sz4Var.c.add(new rz4(view, jl0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(jl0Var, new WeakReference(view), (byte) 17), z);
        }
        za9 za9Var2 = this.f;
        if (za9Var2 != null) {
            za9Var2.add(jl0Var);
        }
        return jl0Var;
    }

    public final void d() {
        za9 za9Var = this.g;
        if (za9Var != null) {
            Iterator it = za9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(plc plcVar, ViewGroup viewGroup) {
        this.h = plcVar;
        this.i = viewGroup;
    }
}
