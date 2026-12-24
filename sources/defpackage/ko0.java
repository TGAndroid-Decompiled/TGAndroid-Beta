package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class ko0 {
    public final cb5 a;
    public final cb5 b;
    public final cb5 c;
    public int d;
    public int e;
    public hq9 f;
    public hq9 g;
    public c6d h;
    public ViewGroup i;
    public ka5 j;
    public boolean k;

    public ko0(cb5 cb5Var, cb5 cb5Var2, cb5 cb5Var3) {
        this.a = cb5Var;
        this.b = cb5Var2;
        this.c = cb5Var3;
    }

    public final io0 a(View view) {
        return c(view, null, false);
    }

    public final io0 b(View view, ao0 ao0Var) {
        return c(view, ao0Var, false);
    }

    public io0 c(View view, ao0 ao0Var, boolean z) {
        io0 io0Var;
        cb5 cb5Var = this.c;
        cb5 cb5Var2 = this.a;
        cb5 cb5Var3 = this.b;
        if (cb5Var2 == cb5Var3 && cb5Var3 == cb5Var) {
            if (cb5Var2 instanceof jo0) {
                io0Var = ((jo0) cb5Var2).b();
            } else {
                io0Var = new io0(cb5Var2, cb5Var2, cb5Var2);
            }
        } else {
            io0 io0Var2 = new io0(cb5Var2, cb5Var3, cb5Var);
            if (cb5Var2 instanceof jo0) {
                ((jo0) cb5Var2).c(io0Var2);
            }
            if (cb5Var3 != cb5Var2 && (cb5Var3 instanceof jo0)) {
                ((jo0) cb5Var3).c(io0Var2);
            }
            if (cb5Var != cb5Var2 && cb5Var != cb5Var3 && (cb5Var instanceof jo0)) {
                ((jo0) cb5Var).c(io0Var2);
            }
            io0Var = io0Var2;
        }
        if (this.k && !io0Var.b0) {
            io0Var.b0 = true;
            io0Var.e0 = true;
        }
        io0Var.q(ao0Var);
        int i = this.d;
        int i2 = this.e;
        io0Var.O = i;
        io0Var.P = i2;
        hq9 hq9Var = this.g;
        if (hq9Var != null && view != null) {
            hq9Var.add(view);
        }
        ka5 ka5Var = this.j;
        if (ka5Var != null && view != null) {
            ka5Var.c.add(new ja5(view, io0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(io0Var, new WeakReference(view), (byte) 17), z);
        }
        hq9 hq9Var2 = this.f;
        if (hq9Var2 != null) {
            hq9Var2.add(io0Var);
        }
        return io0Var;
    }

    public final void d() {
        hq9 hq9Var = this.g;
        if (hq9Var != null) {
            Iterator it = hq9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(c6d c6dVar, ViewGroup viewGroup) {
        this.h = c6dVar;
        this.i = viewGroup;
    }
}
