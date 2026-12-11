package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class tm0 {
    public final q45 a;
    public final q45 b;
    public final q45 c;
    public int d;
    public int e;
    public lg9 f;
    public lg9 g;
    public frc h;
    public ViewGroup i;
    public y35 j;
    public boolean k;

    public tm0(q45 q45Var, q45 q45Var2, q45 q45Var3) {
        this.a = q45Var;
        this.b = q45Var2;
        this.c = q45Var3;
    }

    public final rm0 a(View view) {
        return c(view, null, false);
    }

    public final rm0 b(View view, jm0 jm0Var) {
        return c(view, jm0Var, false);
    }

    public rm0 c(View view, jm0 jm0Var, boolean z) {
        rm0 rm0Var;
        q45 q45Var = this.c;
        q45 q45Var2 = this.a;
        q45 q45Var3 = this.b;
        if (q45Var2 == q45Var3 && q45Var3 == q45Var) {
            if (q45Var2 instanceof sm0) {
                rm0Var = ((sm0) q45Var2).b();
            } else {
                rm0Var = new rm0(q45Var2, q45Var2, q45Var2);
            }
        } else {
            rm0 rm0Var2 = new rm0(q45Var2, q45Var3, q45Var);
            if (q45Var2 instanceof sm0) {
                ((sm0) q45Var2).c(rm0Var2);
            }
            if (q45Var3 != q45Var2 && (q45Var3 instanceof sm0)) {
                ((sm0) q45Var3).c(rm0Var2);
            }
            if (q45Var != q45Var2 && q45Var != q45Var3 && (q45Var instanceof sm0)) {
                ((sm0) q45Var).c(rm0Var2);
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
        lg9 lg9Var = this.g;
        if (lg9Var != null && view != null) {
            lg9Var.add(view);
        }
        y35 y35Var = this.j;
        if (y35Var != null && view != null) {
            y35Var.c.add(new x35(view, rm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(rm0Var, new WeakReference(view), (byte) 17), z);
        }
        lg9 lg9Var2 = this.f;
        if (lg9Var2 != null) {
            lg9Var2.add(rm0Var);
        }
        return rm0Var;
    }

    public final void d() {
        lg9 lg9Var = this.g;
        if (lg9Var != null) {
            Iterator it = lg9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(frc frcVar, ViewGroup viewGroup) {
        this.h = frcVar;
        this.i = viewGroup;
    }
}
