package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ss6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ct6 d;
    public final AbstractList e;
    public final pw4 f;
    public final mx4 g;

    public ss6(pw4 pw4Var, mx4 mx4Var) {
        boolean z;
        ct6 ct6Var;
        this.a = pw4Var.b;
        this.c = pw4Var.c;
        if (pw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        sw4 sw4Var = pw4Var.d;
        if (sw4Var != null) {
            ct6Var = mx4Var.a(sw4Var);
        } else {
            ct6Var = null;
        }
        this.d = ct6Var;
        this.e = new jx4(pw4Var.e, mx4Var);
        this.f = pw4Var;
        this.g = mx4Var;
    }

    public ss6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
