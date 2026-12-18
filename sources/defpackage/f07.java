package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class f07 {
    public final int a;
    public final boolean b;
    public final String c;
    public final p07 d;
    public final AbstractList e;
    public final n15 f;
    public final br4 g;

    public f07(n15 n15Var, br4 br4Var) {
        boolean z;
        p07 p07Var;
        this.a = n15Var.b;
        this.c = n15Var.c;
        if (n15Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        q15 q15Var = n15Var.d;
        if (q15Var != null) {
            p07Var = br4Var.A(q15Var);
        } else {
            p07Var = null;
        }
        this.d = p07Var;
        this.e = new g25(n15Var.e, br4Var);
        this.f = n15Var;
        this.g = br4Var;
    }

    public f07() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
