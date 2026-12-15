package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class tm0 {
    public final g55 a;
    public final g55 b;
    public final g55 c;
    public int d;
    public int e;
    public th9 f;
    public th9 g;
    public ktc h;
    public ViewGroup i;
    public o45 j;
    public boolean k;

    public tm0(g55 g55Var, g55 g55Var2, g55 g55Var3) {
        this.a = g55Var;
        this.b = g55Var2;
        this.c = g55Var3;
    }

    public final rm0 a(View view) {
        return c(view, null, false);
    }

    public final rm0 b(View view, jm0 jm0Var) {
        return c(view, jm0Var, false);
    }

    public rm0 c(View view, jm0 jm0Var, boolean z) {
        rm0 rm0Var;
        g55 g55Var = this.c;
        g55 g55Var2 = this.a;
        g55 g55Var3 = this.b;
        if (g55Var2 == g55Var3 && g55Var3 == g55Var) {
            if (g55Var2 instanceof sm0) {
                rm0Var = ((sm0) g55Var2).b();
            } else {
                rm0Var = new rm0(g55Var2, g55Var2, g55Var2);
            }
        } else {
            rm0 rm0Var2 = new rm0(g55Var2, g55Var3, g55Var);
            if (g55Var2 instanceof sm0) {
                ((sm0) g55Var2).c(rm0Var2);
            }
            if (g55Var3 != g55Var2 && (g55Var3 instanceof sm0)) {
                ((sm0) g55Var3).c(rm0Var2);
            }
            if (g55Var != g55Var2 && g55Var != g55Var3 && (g55Var instanceof sm0)) {
                ((sm0) g55Var).c(rm0Var2);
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
        th9 th9Var = this.g;
        if (th9Var != null && view != null) {
            th9Var.add(view);
        }
        o45 o45Var = this.j;
        if (o45Var != null && view != null) {
            o45Var.c.add(new n45(view, rm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(rm0Var, new WeakReference(view), (byte) 17), z);
        }
        th9 th9Var2 = this.f;
        if (th9Var2 != null) {
            th9Var2.add(rm0Var);
        }
        return rm0Var;
    }

    public final void d() {
        th9 th9Var = this.g;
        if (th9Var != null) {
            Iterator it = th9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(ktc ktcVar, ViewGroup viewGroup) {
        this.h = ktcVar;
        this.i = viewGroup;
    }
}
