package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class im0 {
    public final w25 a;
    public final w25 b;
    public final w25 c;
    public int d;
    public int e;
    public be9 f;
    public be9 g;
    public zoc h;
    public ViewGroup i;
    public e25 j;
    public boolean k;

    public im0(w25 w25Var, w25 w25Var2, w25 w25Var3) {
        this.a = w25Var;
        this.b = w25Var2;
        this.c = w25Var3;
    }

    public final gm0 a(View view) {
        return c(view, null, false);
    }

    public final gm0 b(View view, yl0 yl0Var) {
        return c(view, yl0Var, false);
    }

    public gm0 c(View view, yl0 yl0Var, boolean z) {
        gm0 gm0Var;
        w25 w25Var = this.c;
        w25 w25Var2 = this.a;
        w25 w25Var3 = this.b;
        if (w25Var2 == w25Var3 && w25Var3 == w25Var) {
            if (w25Var2 instanceof hm0) {
                gm0Var = ((hm0) w25Var2).b();
            } else {
                gm0Var = new gm0(w25Var2, w25Var2, w25Var2);
            }
        } else {
            gm0 gm0Var2 = new gm0(w25Var2, w25Var3, w25Var);
            if (w25Var2 instanceof hm0) {
                ((hm0) w25Var2).c(gm0Var2);
            }
            if (w25Var3 != w25Var2 && (w25Var3 instanceof hm0)) {
                ((hm0) w25Var3).c(gm0Var2);
            }
            if (w25Var != w25Var2 && w25Var != w25Var3 && (w25Var instanceof hm0)) {
                ((hm0) w25Var).c(gm0Var2);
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
        be9 be9Var = this.g;
        if (be9Var != null && view != null) {
            be9Var.add(view);
        }
        e25 e25Var = this.j;
        if (e25Var != null && view != null) {
            e25Var.c.add(new d25(view, gm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(gm0Var, new WeakReference(view), (byte) 17), z);
        }
        be9 be9Var2 = this.f;
        if (be9Var2 != null) {
            be9Var2.add(gm0Var);
        }
        return gm0Var;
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
