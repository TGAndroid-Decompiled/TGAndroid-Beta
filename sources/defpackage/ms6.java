package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ms6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ws6 d;
    public final AbstractList e;
    public final kw4 f;
    public final ap3 g;

    public ms6(kw4 kw4Var, ap3 ap3Var) {
        boolean z;
        ws6 ws6Var;
        this.a = kw4Var.b;
        this.c = kw4Var.c;
        if (kw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        nw4 nw4Var = kw4Var.d;
        if (nw4Var != null) {
            ws6Var = ap3Var.C(nw4Var);
        } else {
            ws6Var = null;
        }
        this.d = ws6Var;
        this.e = new ex4(kw4Var.e, ap3Var);
        this.f = kw4Var;
        this.g = ap3Var;
    }

    public ms6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
