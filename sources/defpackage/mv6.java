package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class mv6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final xv6 d;
    public final AbstractList e;
    public final px4 f;
    public final en4 g;

    public mv6(px4 px4Var, en4 en4Var) {
        boolean z;
        xv6 xv6Var;
        this.a = px4Var.b;
        this.c = px4Var.c;
        if (px4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        sx4 sx4Var = px4Var.d;
        if (sx4Var != null) {
            xv6Var = en4Var.I(sx4Var);
        } else {
            xv6Var = null;
        }
        this.d = xv6Var;
        this.e = new jy4(px4Var.e, en4Var);
        this.f = px4Var;
        this.g = en4Var;
    }

    public mv6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
