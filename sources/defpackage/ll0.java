package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class ll0 {
    public final e15 a;
    public final e15 b;
    public final e15 c;
    public int d;
    public int e;
    public gc9 f;
    public gc9 g;
    public xmc h;
    public ViewGroup i;
    public n05 j;
    public boolean k;

    public ll0(e15 e15Var, e15 e15Var2, e15 e15Var3) {
        this.a = e15Var;
        this.b = e15Var2;
        this.c = e15Var3;
    }

    public final jl0 a(View view) {
        return c(view, null, false);
    }

    public final jl0 b(View view, bl0 bl0Var) {
        return c(view, bl0Var, false);
    }

    public jl0 c(View view, bl0 bl0Var, boolean z) {
        jl0 jl0Var;
        e15 e15Var = this.c;
        e15 e15Var2 = this.a;
        e15 e15Var3 = this.b;
        if (e15Var2 == e15Var3 && e15Var3 == e15Var) {
            if (e15Var2 instanceof kl0) {
                jl0Var = ((kl0) e15Var2).b();
            } else {
                jl0Var = new jl0(e15Var2, e15Var2, e15Var2);
            }
        } else {
            jl0 jl0Var2 = new jl0(e15Var2, e15Var3, e15Var);
            if (e15Var2 instanceof kl0) {
                ((kl0) e15Var2).c(jl0Var2);
            }
            if (e15Var3 != e15Var2 && (e15Var3 instanceof kl0)) {
                ((kl0) e15Var3).c(jl0Var2);
            }
            if (e15Var != e15Var2 && e15Var != e15Var3 && (e15Var instanceof kl0)) {
                ((kl0) e15Var).c(jl0Var2);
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
        gc9 gc9Var = this.g;
        if (gc9Var != null && view != null) {
            gc9Var.add(view);
        }
        n05 n05Var = this.j;
        if (n05Var != null && view != null) {
            n05Var.c.add(new m05(view, jl0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(jl0Var, new WeakReference(view), (byte) 17), z);
        }
        gc9 gc9Var2 = this.f;
        if (gc9Var2 != null) {
            gc9Var2.add(jl0Var);
        }
        return jl0Var;
    }

    public final void d() {
        gc9 gc9Var = this.g;
        if (gc9Var != null) {
            Iterator it = gc9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(xmc xmcVar, ViewGroup viewGroup) {
        this.h = xmcVar;
        this.i = viewGroup;
    }
}
