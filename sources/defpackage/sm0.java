package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class sm0 {
    public final q45 a;
    public final q45 b;
    public final q45 c;
    public int d;
    public int e;
    public ug9 f;
    public ug9 g;
    public prc h;
    public ViewGroup i;
    public y35 j;
    public boolean k;

    public sm0(q45 q45Var, q45 q45Var2, q45 q45Var3) {
        this.a = q45Var;
        this.b = q45Var2;
        this.c = q45Var3;
    }

    public final qm0 a(View view) {
        return c(view, null, false);
    }

    public final qm0 b(View view, im0 im0Var) {
        return c(view, im0Var, false);
    }

    public qm0 c(View view, im0 im0Var, boolean z) {
        qm0 qm0Var;
        q45 q45Var = this.c;
        q45 q45Var2 = this.a;
        q45 q45Var3 = this.b;
        if (q45Var2 == q45Var3 && q45Var3 == q45Var) {
            if (q45Var2 instanceof rm0) {
                qm0Var = ((rm0) q45Var2).b();
            } else {
                qm0Var = new qm0(q45Var2, q45Var2, q45Var2);
            }
        } else {
            qm0 qm0Var2 = new qm0(q45Var2, q45Var3, q45Var);
            if (q45Var2 instanceof rm0) {
                ((rm0) q45Var2).c(qm0Var2);
            }
            if (q45Var3 != q45Var2 && (q45Var3 instanceof rm0)) {
                ((rm0) q45Var3).c(qm0Var2);
            }
            if (q45Var != q45Var2 && q45Var != q45Var3 && (q45Var instanceof rm0)) {
                ((rm0) q45Var).c(qm0Var2);
            }
            qm0Var = qm0Var2;
        }
        if (this.k && !qm0Var.a0) {
            qm0Var.a0 = true;
            qm0Var.d0 = true;
        }
        qm0Var.q(im0Var);
        int i = this.d;
        int i2 = this.e;
        qm0Var.M = i;
        qm0Var.N = i2;
        ug9 ug9Var = this.g;
        if (ug9Var != null && view != null) {
            ug9Var.add(view);
        }
        y35 y35Var = this.j;
        if (y35Var != null && view != null) {
            y35Var.c.add(new x35(view, qm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(qm0Var, new WeakReference(view), (byte) 17), z);
        }
        ug9 ug9Var2 = this.f;
        if (ug9Var2 != null) {
            ug9Var2.add(qm0Var);
        }
        return qm0Var;
    }

    public final void d() {
        ug9 ug9Var = this.g;
        if (ug9Var != null) {
            Iterator it = ug9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(prc prcVar, ViewGroup viewGroup) {
        this.h = prcVar;
        this.i = viewGroup;
    }
}
