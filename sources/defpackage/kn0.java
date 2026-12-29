package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class kn0 {
    public final v65 a;
    public final v65 b;
    public final v65 c;
    public int d;
    public int e;
    public oi9 f;
    public oi9 g;
    public tjf h;
    public ViewGroup i;
    public d65 j;
    public boolean k;

    public kn0(v65 v65Var, v65 v65Var2, v65 v65Var3) {
        this.a = v65Var;
        this.b = v65Var2;
        this.c = v65Var3;
    }

    public final in0 a(View view) {
        return c(view, null, false);
    }

    public final in0 b(View view, an0 an0Var) {
        return c(view, an0Var, false);
    }

    public in0 c(View view, an0 an0Var, boolean z) {
        in0 in0Var;
        v65 v65Var = this.c;
        v65 v65Var2 = this.a;
        v65 v65Var3 = this.b;
        if (v65Var2 == v65Var3 && v65Var3 == v65Var) {
            if (v65Var2 instanceof jn0) {
                in0Var = ((jn0) v65Var2).b();
            } else {
                in0Var = new in0(v65Var2, v65Var2, v65Var2);
            }
        } else {
            in0 in0Var2 = new in0(v65Var2, v65Var3, v65Var);
            if (v65Var2 instanceof jn0) {
                ((jn0) v65Var2).c(in0Var2);
            }
            if (v65Var3 != v65Var2 && (v65Var3 instanceof jn0)) {
                ((jn0) v65Var3).c(in0Var2);
            }
            if (v65Var != v65Var2 && v65Var != v65Var3 && (v65Var instanceof jn0)) {
                ((jn0) v65Var).c(in0Var2);
            }
            in0Var = in0Var2;
        }
        if (this.k && !in0Var.b0) {
            in0Var.b0 = true;
            in0Var.e0 = true;
        }
        in0Var.q(an0Var);
        int i = this.d;
        int i2 = this.e;
        in0Var.O = i;
        in0Var.P = i2;
        oi9 oi9Var = this.g;
        if (oi9Var != null && view != null) {
            oi9Var.add(view);
        }
        d65 d65Var = this.j;
        if (d65Var != null && view != null) {
            d65Var.c.add(new c65(view, in0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(in0Var, new WeakReference(view), (byte) 17), z);
        }
        oi9 oi9Var2 = this.f;
        if (oi9Var2 != null) {
            oi9Var2.add(in0Var);
        }
        return in0Var;
    }

    public final void d() {
        oi9 oi9Var = this.g;
        if (oi9Var != null) {
            Iterator it = oi9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(tjf tjfVar, ViewGroup viewGroup) {
        this.h = tjfVar;
        this.i = viewGroup;
    }
}
