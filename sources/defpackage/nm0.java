package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class nm0 {
    public final l35 a;
    public final l35 b;
    public final l35 c;
    public int d;
    public int e;
    public qf9 f;
    public qf9 g;
    public wqc h;
    public ViewGroup i;
    public t25 j;
    public boolean k;

    public nm0(l35 l35Var, l35 l35Var2, l35 l35Var3) {
        this.a = l35Var;
        this.b = l35Var2;
        this.c = l35Var3;
    }

    public final lm0 a(View view) {
        return c(view, null, false);
    }

    public final lm0 b(View view, dm0 dm0Var) {
        return c(view, dm0Var, false);
    }

    public lm0 c(View view, dm0 dm0Var, boolean z) {
        lm0 lm0Var;
        l35 l35Var = this.c;
        l35 l35Var2 = this.a;
        l35 l35Var3 = this.b;
        if (l35Var2 == l35Var3 && l35Var3 == l35Var) {
            if (l35Var2 instanceof mm0) {
                lm0Var = ((mm0) l35Var2).b();
            } else {
                lm0Var = new lm0(l35Var2, l35Var2, l35Var2);
            }
        } else {
            lm0 lm0Var2 = new lm0(l35Var2, l35Var3, l35Var);
            if (l35Var2 instanceof mm0) {
                ((mm0) l35Var2).c(lm0Var2);
            }
            if (l35Var3 != l35Var2 && (l35Var3 instanceof mm0)) {
                ((mm0) l35Var3).c(lm0Var2);
            }
            if (l35Var != l35Var2 && l35Var != l35Var3 && (l35Var instanceof mm0)) {
                ((mm0) l35Var).c(lm0Var2);
            }
            lm0Var = lm0Var2;
        }
        if (this.k && !lm0Var.a0) {
            lm0Var.a0 = true;
            lm0Var.d0 = true;
        }
        lm0Var.q(dm0Var);
        int i = this.d;
        int i2 = this.e;
        lm0Var.M = i;
        lm0Var.N = i2;
        qf9 qf9Var = this.g;
        if (qf9Var != null && view != null) {
            qf9Var.add(view);
        }
        t25 t25Var = this.j;
        if (t25Var != null && view != null) {
            t25Var.c.add(new s25(view, lm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(lm0Var, new WeakReference(view), (byte) 17), z);
        }
        qf9 qf9Var2 = this.f;
        if (qf9Var2 != null) {
            qf9Var2.add(lm0Var);
        }
        return lm0Var;
    }

    public final void d() {
        qf9 qf9Var = this.g;
        if (qf9Var != null) {
            Iterator it = qf9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(wqc wqcVar, ViewGroup viewGroup) {
        this.h = wqcVar;
        this.i = viewGroup;
    }
}
