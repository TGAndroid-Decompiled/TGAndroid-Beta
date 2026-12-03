package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class im0 {
    public final v25 a;
    public final v25 b;
    public final v25 c;
    public int d;
    public int e;
    public ae9 f;
    public ae9 g;
    public yoc h;
    public ViewGroup i;
    public d25 j;
    public boolean k;

    public im0(v25 v25Var, v25 v25Var2, v25 v25Var3) {
        this.a = v25Var;
        this.b = v25Var2;
        this.c = v25Var3;
    }

    public final gm0 a(View view) {
        return c(view, null, false);
    }

    public final gm0 b(View view, yl0 yl0Var) {
        return c(view, yl0Var, false);
    }

    public gm0 c(View view, yl0 yl0Var, boolean z) {
        gm0 gm0Var;
        v25 v25Var = this.c;
        v25 v25Var2 = this.a;
        v25 v25Var3 = this.b;
        if (v25Var2 == v25Var3 && v25Var3 == v25Var) {
            if (v25Var2 instanceof hm0) {
                gm0Var = ((hm0) v25Var2).b();
            } else {
                gm0Var = new gm0(v25Var2, v25Var2, v25Var2);
            }
        } else {
            gm0 gm0Var2 = new gm0(v25Var2, v25Var3, v25Var);
            if (v25Var2 instanceof hm0) {
                ((hm0) v25Var2).c(gm0Var2);
            }
            if (v25Var3 != v25Var2 && (v25Var3 instanceof hm0)) {
                ((hm0) v25Var3).c(gm0Var2);
            }
            if (v25Var != v25Var2 && v25Var != v25Var3 && (v25Var instanceof hm0)) {
                ((hm0) v25Var).c(gm0Var2);
            }
            gm0Var = gm0Var2;
        }
        if (this.k && !gm0Var.Y) {
            gm0Var.Y = true;
            gm0Var.b0 = true;
        }
        gm0Var.q(yl0Var);
        int i = this.d;
        int i2 = this.e;
        gm0Var.L = i;
        gm0Var.M = i2;
        ae9 ae9Var = this.g;
        if (ae9Var != null && view != null) {
            ae9Var.add(view);
        }
        d25 d25Var = this.j;
        if (d25Var != null && view != null) {
            d25Var.c.add(new c25(view, gm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(gm0Var, new WeakReference(view), (byte) 17), z);
        }
        ae9 ae9Var2 = this.f;
        if (ae9Var2 != null) {
            ae9Var2.add(gm0Var);
        }
        return gm0Var;
    }

    public final void d() {
        ae9 ae9Var = this.g;
        if (ae9Var != null) {
            Iterator it = ae9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(yoc yocVar, ViewGroup viewGroup) {
        this.h = yocVar;
        this.i = viewGroup;
    }
}
