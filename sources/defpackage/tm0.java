package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class tm0 {
    public final e55 a;
    public final e55 b;
    public final e55 c;
    public int d;
    public int e;
    public rh9 f;
    public rh9 g;
    public itc h;
    public ViewGroup i;
    public m45 j;
    public boolean k;

    public tm0(e55 e55Var, e55 e55Var2, e55 e55Var3) {
        this.a = e55Var;
        this.b = e55Var2;
        this.c = e55Var3;
    }

    public final rm0 a(View view) {
        return c(view, null, false);
    }

    public final rm0 b(View view, jm0 jm0Var) {
        return c(view, jm0Var, false);
    }

    public rm0 c(View view, jm0 jm0Var, boolean z) {
        rm0 rm0Var;
        e55 e55Var = this.c;
        e55 e55Var2 = this.a;
        e55 e55Var3 = this.b;
        if (e55Var2 == e55Var3 && e55Var3 == e55Var) {
            if (e55Var2 instanceof sm0) {
                rm0Var = ((sm0) e55Var2).b();
            } else {
                rm0Var = new rm0(e55Var2, e55Var2, e55Var2);
            }
        } else {
            rm0 rm0Var2 = new rm0(e55Var2, e55Var3, e55Var);
            if (e55Var2 instanceof sm0) {
                ((sm0) e55Var2).c(rm0Var2);
            }
            if (e55Var3 != e55Var2 && (e55Var3 instanceof sm0)) {
                ((sm0) e55Var3).c(rm0Var2);
            }
            if (e55Var != e55Var2 && e55Var != e55Var3 && (e55Var instanceof sm0)) {
                ((sm0) e55Var).c(rm0Var2);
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
        rh9 rh9Var = this.g;
        if (rh9Var != null && view != null) {
            rh9Var.add(view);
        }
        m45 m45Var = this.j;
        if (m45Var != null && view != null) {
            m45Var.c.add(new l45(view, rm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(rm0Var, new WeakReference(view), (byte) 17), z);
        }
        rh9 rh9Var2 = this.f;
        if (rh9Var2 != null) {
            rh9Var2.add(rm0Var);
        }
        return rm0Var;
    }

    public final void d() {
        rh9 rh9Var = this.g;
        if (rh9Var != null) {
            Iterator it = rh9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(itc itcVar, ViewGroup viewGroup) {
        this.h = itcVar;
        this.i = viewGroup;
    }
}
