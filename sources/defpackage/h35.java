package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
public final class h35 {
    public final SparseArray a;

    public h35(byte b) {
        switch (b) {
            case 1:
                this.a = new SparseArray();
                return;
            default:
                this.a = new SparseArray();
                return;
        }
    }

    public final t17 a(o25 o25Var) {
        int i = o25Var.a;
        SparseArray sparseArray = this.a;
        g35 g35Var = (g35) sparseArray.get(i);
        if (g35Var == null) {
            int i2 = o25Var.b;
            int i3 = o25Var.a;
            long j = o25Var.d;
            String str = o25Var.e;
            g35Var = new g35(o25Var, new t17(i2, i3, o25Var.f, o25Var.g, o25Var.h, o25Var.i, j, o25Var.j, str, o25Var.c));
            sparseArray.put(i3, g35Var);
        }
        return g35Var.b;
    }

    public final o25 b(t17 t17Var) {
        g35 g35Var = (g35) this.a.get(t17Var.C);
        if (g35Var != null && g35Var.b == t17Var) {
            return g35Var.a;
        }
        return null;
    }

    public final void c(o35 o35Var, f35 f35Var) {
        boolean z;
        o25 o25Var;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            g35 g35Var = (g35) this.a.valueAt(size);
            o25 o25Var2 = g35Var.a;
            o25 c = o35Var.c(o25Var2.a, o25Var2.c);
            if (c == null) {
                c = o35Var.c(g35Var.a.a, !o25Var.c);
            }
            if (c == null) {
                if (!f35Var.d(g35Var.b)) {
                    this.a.removeAt(size);
                }
            } else if (c != g35Var.a) {
                t17 t17Var = g35Var.b;
                if (TextUtils.equals(t17Var.I, c.e) && t17Var.H == c.j && t17Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                t17Var.B = c.b;
                t17Var.D = c.d;
                t17Var.I = c.e;
                t17Var.J = c.f;
                t17Var.E = c.g;
                t17Var.F = c.h;
                t17Var.G = c.i;
                t17Var.H = c.j;
                if (z) {
                    synchronized (t17Var) {
                        t17Var.V = false;
                        t17Var.W = false;
                        t17Var.m = 0L;
                        t17Var.P = 0L;
                        t17Var.b = c.c;
                    }
                }
                g35Var.a = c;
            } else {
                continue;
            }
        }
    }
}
