package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class jo0 {
    public final ab5 a;
    public final ab5 b;
    public final ab5 c;
    public int d;
    public int e;
    public hp9 f;
    public hp9 g;
    public r4d h;
    public ViewGroup i;
    public ia5 j;
    public boolean k;

    public jo0(ab5 ab5Var, ab5 ab5Var2, ab5 ab5Var3) {
        this.a = ab5Var;
        this.b = ab5Var2;
        this.c = ab5Var3;
    }

    public final ho0 a(View view) {
        return c(view, null, false);
    }

    public final ho0 b(View view, zn0 zn0Var) {
        return c(view, zn0Var, false);
    }

    public ho0 c(View view, zn0 zn0Var, boolean z) {
        ho0 ho0Var;
        ab5 ab5Var = this.c;
        ab5 ab5Var2 = this.a;
        ab5 ab5Var3 = this.b;
        if (ab5Var2 == ab5Var3 && ab5Var3 == ab5Var) {
            if (ab5Var2 instanceof io0) {
                ho0Var = ((io0) ab5Var2).b();
            } else {
                ho0Var = new ho0(ab5Var2, ab5Var2, ab5Var2);
            }
        } else {
            ho0 ho0Var2 = new ho0(ab5Var2, ab5Var3, ab5Var);
            if (ab5Var2 instanceof io0) {
                ((io0) ab5Var2).c(ho0Var2);
            }
            if (ab5Var3 != ab5Var2 && (ab5Var3 instanceof io0)) {
                ((io0) ab5Var3).c(ho0Var2);
            }
            if (ab5Var != ab5Var2 && ab5Var != ab5Var3 && (ab5Var instanceof io0)) {
                ((io0) ab5Var).c(ho0Var2);
            }
            ho0Var = ho0Var2;
        }
        if (this.k && !ho0Var.b0) {
            ho0Var.b0 = true;
            ho0Var.e0 = true;
        }
        ho0Var.q(zn0Var);
        int i = this.d;
        int i2 = this.e;
        ho0Var.O = i;
        ho0Var.P = i2;
        hp9 hp9Var = this.g;
        if (hp9Var != null && view != null) {
            hp9Var.add(view);
        }
        ia5 ia5Var = this.j;
        if (ia5Var != null && view != null) {
            ia5Var.c.add(new ha5(view, ho0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(ho0Var, new WeakReference(view), (byte) 17), z);
        }
        hp9 hp9Var2 = this.f;
        if (hp9Var2 != null) {
            hp9Var2.add(ho0Var);
        }
        return ho0Var;
    }

    public final void d() {
        hp9 hp9Var = this.g;
        if (hp9Var != null) {
            Iterator it = hp9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(r4d r4dVar, ViewGroup viewGroup) {
        this.h = r4dVar;
        this.i = viewGroup;
    }
}
