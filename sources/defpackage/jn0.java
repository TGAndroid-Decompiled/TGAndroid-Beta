package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class jn0 {
    public final t95 a;
    public final t95 b;
    public final t95 c;
    public int d;
    public int e;
    public oo9 f;
    public oo9 g;
    public s3d h;
    public ViewGroup i;
    public b95 j;
    public boolean k;

    public jn0(t95 t95Var, t95 t95Var2, t95 t95Var3) {
        this.a = t95Var;
        this.b = t95Var2;
        this.c = t95Var3;
    }

    public final hn0 a(View view) {
        return c(view, null, false);
    }

    public final hn0 b(View view, zm0 zm0Var) {
        return c(view, zm0Var, false);
    }

    public hn0 c(View view, zm0 zm0Var, boolean z) {
        hn0 hn0Var;
        t95 t95Var = this.c;
        t95 t95Var2 = this.a;
        t95 t95Var3 = this.b;
        if (t95Var2 == t95Var3 && t95Var3 == t95Var) {
            if (t95Var2 instanceof in0) {
                hn0Var = ((in0) t95Var2).b();
            } else {
                hn0Var = new hn0(t95Var2, t95Var2, t95Var2);
            }
        } else {
            hn0 hn0Var2 = new hn0(t95Var2, t95Var3, t95Var);
            if (t95Var2 instanceof in0) {
                ((in0) t95Var2).c(hn0Var2);
            }
            if (t95Var3 != t95Var2 && (t95Var3 instanceof in0)) {
                ((in0) t95Var3).c(hn0Var2);
            }
            if (t95Var != t95Var2 && t95Var != t95Var3 && (t95Var instanceof in0)) {
                ((in0) t95Var).c(hn0Var2);
            }
            hn0Var = hn0Var2;
        }
        if (this.k && !hn0Var.d0) {
            hn0Var.d0 = true;
            hn0Var.g0 = true;
        }
        hn0Var.q(zm0Var);
        int i = this.d;
        int i2 = this.e;
        hn0Var.P = i;
        hn0Var.Q = i2;
        oo9 oo9Var = this.g;
        if (oo9Var != null && view != null) {
            oo9Var.add(view);
        }
        b95 b95Var = this.j;
        if (b95Var != null && view != null) {
            b95Var.c.add(new a95(view, hn0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new n(hn0Var, new WeakReference(view), (byte) 17), z);
        }
        oo9 oo9Var2 = this.f;
        if (oo9Var2 != null) {
            oo9Var2.add(hn0Var);
        }
        return hn0Var;
    }

    public final void d() {
        oo9 oo9Var = this.g;
        if (oo9Var != null) {
            Iterator it = oo9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(s3d s3dVar, ViewGroup viewGroup) {
        this.h = s3dVar;
        this.i = viewGroup;
    }
}
