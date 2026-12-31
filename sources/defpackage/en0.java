package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class en0 {
    public final b45 a;
    public final b45 b;
    public final b45 c;
    public int d;
    public int e;
    public ed9 f;
    public ed9 g;
    public xrf h;
    public ViewGroup i;
    public j35 j;
    public boolean k;

    public en0(b45 b45Var, b45 b45Var2, b45 b45Var3) {
        this.a = b45Var;
        this.b = b45Var2;
        this.c = b45Var3;
    }

    public final cn0 a(View view) {
        return c(view, null, false);
    }

    public final cn0 b(View view, um0 um0Var) {
        return c(view, um0Var, false);
    }

    public cn0 c(View view, um0 um0Var, boolean z) {
        cn0 cn0Var;
        b45 b45Var = this.c;
        b45 b45Var2 = this.a;
        b45 b45Var3 = this.b;
        if (b45Var2 == b45Var3 && b45Var3 == b45Var) {
            if (b45Var2 instanceof dn0) {
                cn0Var = ((dn0) b45Var2).b();
            } else {
                cn0Var = new cn0(b45Var2, b45Var2, b45Var2);
            }
        } else {
            cn0 cn0Var2 = new cn0(b45Var2, b45Var3, b45Var);
            if (b45Var2 instanceof dn0) {
                ((dn0) b45Var2).c(cn0Var2);
            }
            if (b45Var3 != b45Var2 && (b45Var3 instanceof dn0)) {
                ((dn0) b45Var3).c(cn0Var2);
            }
            if (b45Var != b45Var2 && b45Var != b45Var3 && (b45Var instanceof dn0)) {
                ((dn0) b45Var).c(cn0Var2);
            }
            cn0Var = cn0Var2;
        }
        if (this.k && !cn0Var.b0) {
            cn0Var.b0 = true;
            cn0Var.e0 = true;
        }
        cn0Var.q(um0Var);
        int i = this.d;
        int i2 = this.e;
        cn0Var.O = i;
        cn0Var.P = i2;
        ed9 ed9Var = this.g;
        if (ed9Var != null && view != null) {
            ed9Var.add(view);
        }
        j35 j35Var = this.j;
        if (j35Var != null && view != null) {
            j35Var.c.add(new i35(view, cn0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(cn0Var, new WeakReference(view), (byte) 17), z);
        }
        ed9 ed9Var2 = this.f;
        if (ed9Var2 != null) {
            ed9Var2.add(cn0Var);
        }
        return cn0Var;
    }

    public final void d() {
        ed9 ed9Var = this.g;
        if (ed9Var != null) {
            Iterator it = ed9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(xrf xrfVar, ViewGroup viewGroup) {
        this.h = xrfVar;
        this.i = viewGroup;
    }
}
