package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;
public class lm0 {
    public final f15 a;
    public final f15 b;
    public final f15 c;
    public int d;
    public int e;
    public jb9 f;
    public jb9 g;
    public amc h;
    public ViewGroup i;
    public o05 j;
    public boolean k;

    public lm0(f15 f15Var, f15 f15Var2, f15 f15Var3) {
        this.a = f15Var;
        this.b = f15Var2;
        this.c = f15Var3;
    }

    public final jm0 a(View view) {
        return c(view, null, false);
    }

    public final jm0 b(View view, bm0 bm0Var) {
        return c(view, bm0Var, false);
    }

    public jm0 c(View view, bm0 bm0Var, boolean z) {
        jm0 jm0Var;
        f15 f15Var = this.c;
        f15 f15Var2 = this.a;
        f15 f15Var3 = this.b;
        if (f15Var2 == f15Var3 && f15Var3 == f15Var) {
            if (f15Var2 instanceof km0) {
                jm0Var = ((km0) f15Var2).b();
            } else {
                jm0Var = new jm0(f15Var2, f15Var2, f15Var2);
            }
        } else {
            jm0 jm0Var2 = new jm0(f15Var2, f15Var3, f15Var);
            if (f15Var2 instanceof km0) {
                ((km0) f15Var2).c(jm0Var2);
            }
            if (f15Var3 != f15Var2 && (f15Var3 instanceof km0)) {
                ((km0) f15Var3).c(jm0Var2);
            }
            if (f15Var != f15Var2 && f15Var != f15Var3 && (f15Var instanceof km0)) {
                ((km0) f15Var).c(jm0Var2);
            }
            jm0Var = jm0Var2;
        }
        if (this.k && !jm0Var.Y) {
            jm0Var.Y = true;
            jm0Var.b0 = true;
        }
        jm0Var.q(bm0Var);
        int i = this.d;
        int i2 = this.e;
        jm0Var.L = i;
        jm0Var.M = i2;
        jb9 jb9Var = this.g;
        if (jb9Var != null && view != null) {
            jb9Var.add(view);
        }
        o05 o05Var = this.j;
        if (o05Var != null && view != null) {
            o05Var.c.add(new n05(view, jm0Var));
        }
        if (this.h != null && this.i != null && view != null) {
            this.h.d(view, this.i, new o(jm0Var, new WeakReference(view), (byte) 17), z);
        }
        jb9 jb9Var2 = this.f;
        if (jb9Var2 != null) {
            jb9Var2.add(jm0Var);
        }
        return jm0Var;
    }

    public final void d() {
        jb9 jb9Var = this.g;
        if (jb9Var != null) {
            Iterator it = jb9Var.iterator();
            while (it.hasNext()) {
                ((View) it.next()).invalidate();
            }
        }
    }

    public final void e(amc amcVar, ViewGroup viewGroup) {
        this.h = amcVar;
        this.i = viewGroup;
    }
}
