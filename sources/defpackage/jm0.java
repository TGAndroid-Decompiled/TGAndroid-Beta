package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class jm0 {
    public final x25 a;
    public final x25 b;
    public final x25 c;
    public int d;
    public int e;
    public be9 f;
    public be9 g;
    public zoc h;
    public ViewGroup i;
    public f25 j;
    public boolean k;

    public jm0(x25 x25Var, x25 x25Var2, x25 x25Var3) {
        this.a = x25Var;
        this.b = x25Var2;
        this.c = x25Var3;
    }

    public final hm0 a(View view) {
        return c(view, null, false);
    }

    public final hm0 b(View view, zl0 zl0Var) {
        return c(view, zl0Var, false);
    }

    public hm0 c(View view, zl0 zl0Var, boolean z) {
        hm0 hm0Var;
        x25 x25Var = this.c;
        x25 x25Var2 = this.a;
        x25 x25Var3 = this.b;
        if (x25Var2 == x25Var3 && x25Var3 == x25Var) {
            if (x25Var2 instanceof im0) {
                hm0Var = ((im0) x25Var2).b();
            } else {
                hm0Var = new hm0(x25Var2, x25Var2, x25Var2);
            }
        } else {
            hm0 hm0Var2 = new hm0(x25Var2, x25Var3, x25Var);
            if (x25Var2 instanceof im0) {
                ((im0) x25Var2).c(hm0Var2);
            }
            if (x25Var3 != x25Var2 && (x25Var3 instanceof im0)) {
                ((im0) x25Var3).c(hm0Var2);
            }
            if (x25Var != x25Var2 && x25Var != x25Var3 && (x25Var instanceof im0)) {
                ((im0) x25Var).c(hm0Var2);
            }
            hm0Var = hm0Var2;
        }
        if (this.k && !hm0Var.Y) {
            hm0Var.Y = true;
            hm0Var.b0 = true;
        }
        hm0Var.q(zl0Var);
        int i = this.d;
        int i2 = this.e;
        hm0Var.L = i;
        hm0Var.M = i2;
        be9 be9Var = this.g;
        if (be9Var != null && view != null) {
            be9Var.add(view);
        }
        f25 f25Var = this.j;
        if (f25Var != null && view != null) {
            f25Var.c.add(new e25(view, hm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(hm0Var, new WeakReference(view), (byte) 17), z);
        }
        be9 be9Var2 = this.f;
        if (be9Var2 != null) {
            be9Var2.add(hm0Var);
        }
        return hm0Var;
    }

    public final void d() {
        be9 be9Var = this.g;
        if (be9Var != null) {
            Iterator it = be9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(zoc zocVar, ViewGroup viewGroup) {
        this.h = zocVar;
        this.i = viewGroup;
    }
}
