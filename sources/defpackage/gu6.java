package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class gu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final qu6 d;
    public final AbstractList e;
    public final fx4 f;
    public final pd3 g;

    public gu6(fx4 fx4Var, pd3 pd3Var) {
        boolean z;
        qu6 qu6Var;
        this.a = fx4Var.b;
        this.c = fx4Var.c;
        if (fx4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ix4 ix4Var = fx4Var.d;
        if (ix4Var != null) {
            qu6Var = pd3Var.B(ix4Var);
        } else {
            qu6Var = null;
        }
        this.d = qu6Var;
        this.e = new ay4(fx4Var.e, pd3Var);
        this.f = fx4Var;
        this.g = pd3Var;
    }

    public gu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
