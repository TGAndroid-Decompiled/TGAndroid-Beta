package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class tm0 {
    public final b55 a;
    public final b55 b;
    public final b55 c;
    public int d;
    public int e;
    public nh9 f;
    public nh9 g;
    public ysc h;
    public ViewGroup i;
    public j45 j;
    public boolean k;

    public tm0(b55 b55Var, b55 b55Var2, b55 b55Var3) {
        this.a = b55Var;
        this.b = b55Var2;
        this.c = b55Var3;
    }

    public final rm0 a(View view) {
        return c(view, null, false);
    }

    public final rm0 b(View view, jm0 jm0Var) {
        return c(view, jm0Var, false);
    }

    public rm0 c(View view, jm0 jm0Var, boolean z) {
        rm0 rm0Var;
        b55 b55Var = this.c;
        b55 b55Var2 = this.a;
        b55 b55Var3 = this.b;
        if (b55Var2 == b55Var3 && b55Var3 == b55Var) {
            if (b55Var2 instanceof sm0) {
                rm0Var = ((sm0) b55Var2).b();
            } else {
                rm0Var = new rm0(b55Var2, b55Var2, b55Var2);
            }
        } else {
            rm0 rm0Var2 = new rm0(b55Var2, b55Var3, b55Var);
            if (b55Var2 instanceof sm0) {
                ((sm0) b55Var2).c(rm0Var2);
            }
            if (b55Var3 != b55Var2 && (b55Var3 instanceof sm0)) {
                ((sm0) b55Var3).c(rm0Var2);
            }
            if (b55Var != b55Var2 && b55Var != b55Var3 && (b55Var instanceof sm0)) {
                ((sm0) b55Var).c(rm0Var2);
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
        nh9 nh9Var = this.g;
        if (nh9Var != null && view != null) {
            nh9Var.add(view);
        }
        j45 j45Var = this.j;
        if (j45Var != null && view != null) {
            j45Var.c.add(new i45(view, rm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(rm0Var, new WeakReference(view), (byte) 17), z);
        }
        nh9 nh9Var2 = this.f;
        if (nh9Var2 != null) {
            nh9Var2.add(rm0Var);
        }
        return rm0Var;
    }

    public final void d() {
        nh9 nh9Var = this.g;
        if (nh9Var != null) {
            Iterator it = nh9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(ysc yscVar, ViewGroup viewGroup) {
        this.h = yscVar;
        this.i = viewGroup;
    }
}
