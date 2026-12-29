package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class rv6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final bw6 d;
    public final AbstractList e;
    public final my4 f;
    public final nk4 g;

    public rv6(my4 my4Var, nk4 nk4Var) {
        boolean z;
        bw6 bw6Var;
        this.a = my4Var.b;
        this.c = my4Var.c;
        if (my4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        py4 py4Var = my4Var.d;
        if (py4Var != null) {
            bw6Var = nk4Var.I1(py4Var);
        } else {
            bw6Var = null;
        }
        this.d = bw6Var;
        this.e = new fz4(my4Var.e, nk4Var);
        this.f = my4Var;
        this.g = nk4Var;
    }

    public rv6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
