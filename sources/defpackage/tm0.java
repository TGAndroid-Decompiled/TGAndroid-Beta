package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class tm0 {
    public final d55 a;
    public final d55 b;
    public final d55 c;
    public int d;
    public int e;
    public qh9 f;
    public qh9 g;
    public gtc h;
    public ViewGroup i;
    public l45 j;
    public boolean k;

    public tm0(d55 d55Var, d55 d55Var2, d55 d55Var3) {
        this.a = d55Var;
        this.b = d55Var2;
        this.c = d55Var3;
    }

    public final rm0 a(View view) {
        return c(view, null, false);
    }

    public final rm0 b(View view, jm0 jm0Var) {
        return c(view, jm0Var, false);
    }

    public rm0 c(View view, jm0 jm0Var, boolean z) {
        rm0 rm0Var;
        d55 d55Var = this.c;
        d55 d55Var2 = this.a;
        d55 d55Var3 = this.b;
        if (d55Var2 == d55Var3 && d55Var3 == d55Var) {
            if (d55Var2 instanceof sm0) {
                rm0Var = ((sm0) d55Var2).b();
            } else {
                rm0Var = new rm0(d55Var2, d55Var2, d55Var2);
            }
        } else {
            rm0 rm0Var2 = new rm0(d55Var2, d55Var3, d55Var);
            if (d55Var2 instanceof sm0) {
                ((sm0) d55Var2).c(rm0Var2);
            }
            if (d55Var3 != d55Var2 && (d55Var3 instanceof sm0)) {
                ((sm0) d55Var3).c(rm0Var2);
            }
            if (d55Var != d55Var2 && d55Var != d55Var3 && (d55Var instanceof sm0)) {
                ((sm0) d55Var).c(rm0Var2);
            }
            rm0Var = rm0Var2;
        }
        if (this.k && !rm0Var.a0) {
            rm0Var.a0 = true;
            rm0Var.d0 = true;
        }
        rm0Var.q(jm0Var);
        int i = this.d;
        int i2 = this.e;
        rm0Var.M = i;
        rm0Var.N = i2;
        qh9 qh9Var = this.g;
        if (qh9Var != null && view != null) {
            qh9Var.add(view);
        }
        l45 l45Var = this.j;
        if (l45Var != null && view != null) {
            l45Var.c.add(new k45(view, rm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(rm0Var, new WeakReference(view), (byte) 17), z);
        }
        qh9 qh9Var2 = this.f;
        if (qh9Var2 != null) {
            qh9Var2.add(rm0Var);
        }
        return rm0Var;
    }

    public final void d() {
        qh9 qh9Var = this.g;
        if (qh9Var != null) {
            Iterator it = qh9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(gtc gtcVar, ViewGroup viewGroup) {
        this.h = gtcVar;
        this.i = viewGroup;
    }
}
