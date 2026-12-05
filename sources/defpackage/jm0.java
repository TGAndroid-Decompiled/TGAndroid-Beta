package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class jm0 {
    public final f35 a;
    public final f35 b;
    public final f35 c;
    public int d;
    public int e;
    public gf9 f;
    public gf9 g;
    public pqc h;
    public ViewGroup i;
    public n25 j;
    public boolean k;

    public jm0(f35 f35Var, f35 f35Var2, f35 f35Var3) {
        this.a = f35Var;
        this.b = f35Var2;
        this.c = f35Var3;
    }

    public final hm0 a(View view) {
        return c(view, null, false);
    }

    public final hm0 b(View view, zl0 zl0Var) {
        return c(view, zl0Var, false);
    }

    public hm0 c(View view, zl0 zl0Var, boolean z) {
        hm0 hm0Var;
        f35 f35Var = this.c;
        f35 f35Var2 = this.a;
        f35 f35Var3 = this.b;
        if (f35Var2 == f35Var3 && f35Var3 == f35Var) {
            if (f35Var2 instanceof im0) {
                hm0Var = ((im0) f35Var2).b();
            } else {
                hm0Var = new hm0(f35Var2, f35Var2, f35Var2);
            }
        } else {
            hm0 hm0Var2 = new hm0(f35Var2, f35Var3, f35Var);
            if (f35Var2 instanceof im0) {
                ((im0) f35Var2).c(hm0Var2);
            }
            if (f35Var3 != f35Var2 && (f35Var3 instanceof im0)) {
                ((im0) f35Var3).c(hm0Var2);
            }
            if (f35Var != f35Var2 && f35Var != f35Var3 && (f35Var instanceof im0)) {
                ((im0) f35Var).c(hm0Var2);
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
        gf9 gf9Var = this.g;
        if (gf9Var != null && view != null) {
            gf9Var.add(view);
        }
        n25 n25Var = this.j;
        if (n25Var != null && view != null) {
            n25Var.c.add(new m25(view, hm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(hm0Var, new WeakReference(view), (byte) 17), z);
        }
        gf9 gf9Var2 = this.f;
        if (gf9Var2 != null) {
            gf9Var2.add(hm0Var);
        }
        return hm0Var;
    }

    public final void d() {
        gf9 gf9Var = this.g;
        if (gf9Var != null) {
            Iterator it = gf9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(pqc pqcVar, ViewGroup viewGroup) {
        this.h = pqcVar;
        this.i = viewGroup;
    }
}
