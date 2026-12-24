package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class sm0 {
    public final p55 a;
    public final p55 b;
    public final p55 c;
    public int d;
    public int e;
    public oj9 f;
    public oj9 g;
    public rwc h;
    public ViewGroup i;
    public x45 j;
    public boolean k;

    public sm0(p55 p55Var, p55 p55Var2, p55 p55Var3) {
        this.a = p55Var;
        this.b = p55Var2;
        this.c = p55Var3;
    }

    public final qm0 a(View view) {
        return c(view, null, false);
    }

    public final qm0 b(View view, im0 im0Var) {
        return c(view, im0Var, false);
    }

    public qm0 c(View view, im0 im0Var, boolean z) {
        qm0 qm0Var;
        p55 p55Var = this.c;
        p55 p55Var2 = this.a;
        p55 p55Var3 = this.b;
        if (p55Var2 == p55Var3 && p55Var3 == p55Var) {
            if (p55Var2 instanceof rm0) {
                qm0Var = ((rm0) p55Var2).b();
            } else {
                qm0Var = new qm0(p55Var2, p55Var2, p55Var2);
            }
        } else {
            qm0 qm0Var2 = new qm0(p55Var2, p55Var3, p55Var);
            if (p55Var2 instanceof rm0) {
                ((rm0) p55Var2).c(qm0Var2);
            }
            if (p55Var3 != p55Var2 && (p55Var3 instanceof rm0)) {
                ((rm0) p55Var3).c(qm0Var2);
            }
            if (p55Var != p55Var2 && p55Var != p55Var3 && (p55Var instanceof rm0)) {
                ((rm0) p55Var).c(qm0Var2);
            }
            qm0Var = qm0Var2;
        }
        if (this.k && !qm0Var.Y) {
            qm0Var.Y = true;
            qm0Var.b0 = true;
        }
        qm0Var.q(im0Var);
        int i = this.d;
        int i2 = this.e;
        qm0Var.L = i;
        qm0Var.M = i2;
        oj9 oj9Var = this.g;
        if (oj9Var != null && view != null) {
            oj9Var.add(view);
        }
        x45 x45Var = this.j;
        if (x45Var != null && view != null) {
            x45Var.c.add(new w45(view, qm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(qm0Var, new WeakReference(view), (byte) 17), z);
        }
        oj9 oj9Var2 = this.f;
        if (oj9Var2 != null) {
            oj9Var2.add(qm0Var);
        }
        return qm0Var;
    }

    public final void d() {
        oj9 oj9Var = this.g;
        if (oj9Var != null) {
            Iterator it = oj9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(rwc rwcVar, ViewGroup viewGroup) {
        this.h = rwcVar;
        this.i = viewGroup;
    }
}
