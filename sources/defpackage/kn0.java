package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class kn0 {
    public final u65 a;
    public final u65 b;
    public final u65 c;
    public int d;
    public int e;
    public wg9 f;
    public wg9 g;
    public wff h;
    public ViewGroup i;
    public c65 j;
    public boolean k;

    public kn0(u65 u65Var, u65 u65Var2, u65 u65Var3) {
        this.a = u65Var;
        this.b = u65Var2;
        this.c = u65Var3;
    }

    public final in0 a(View view) {
        return c(view, null, false);
    }

    public final in0 b(View view, an0 an0Var) {
        return c(view, an0Var, false);
    }

    public in0 c(View view, an0 an0Var, boolean z) {
        in0 in0Var;
        u65 u65Var = this.c;
        u65 u65Var2 = this.a;
        u65 u65Var3 = this.b;
        if (u65Var2 == u65Var3 && u65Var3 == u65Var) {
            if (u65Var2 instanceof jn0) {
                in0Var = ((jn0) u65Var2).b();
            } else {
                in0Var = new in0(u65Var2, u65Var2, u65Var2);
            }
        } else {
            in0 in0Var2 = new in0(u65Var2, u65Var3, u65Var);
            if (u65Var2 instanceof jn0) {
                ((jn0) u65Var2).c(in0Var2);
            }
            if (u65Var3 != u65Var2 && (u65Var3 instanceof jn0)) {
                ((jn0) u65Var3).c(in0Var2);
            }
            if (u65Var != u65Var2 && u65Var != u65Var3 && (u65Var instanceof jn0)) {
                ((jn0) u65Var).c(in0Var2);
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
        wg9 wg9Var = this.g;
        if (wg9Var != null && view != null) {
            wg9Var.add(view);
        }
        c65 c65Var = this.j;
        if (c65Var != null && view != null) {
            c65Var.c.add(new b65(view, in0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(in0Var, new WeakReference(view), (byte) 17), z);
        }
        wg9 wg9Var2 = this.f;
        if (wg9Var2 != null) {
            wg9Var2.add(in0Var);
        }
        return in0Var;
    }

    public final void d() {
        wg9 wg9Var = this.g;
        if (wg9Var != null) {
            Iterator it = wg9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(wff wffVar, ViewGroup viewGroup) {
        this.h = wffVar;
        this.i = viewGroup;
    }
}
