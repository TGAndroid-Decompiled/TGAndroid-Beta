package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ju6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uu6 d;
    public final AbstractList e;
    public final ix4 f;
    public final pd3 g;

    public ju6(ix4 ix4Var, pd3 pd3Var) {
        boolean z;
        uu6 uu6Var;
        this.a = ix4Var.b;
        this.c = ix4Var.c;
        if (ix4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        lx4 lx4Var = ix4Var.d;
        if (lx4Var != null) {
            uu6Var = pd3Var.B(lx4Var);
        } else {
            uu6Var = null;
        }
        this.d = uu6Var;
        this.e = new dy4(ix4Var.e, pd3Var);
        this.f = ix4Var;
        this.g = pd3Var;
    }

    public ju6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
