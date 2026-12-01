package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class hr6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final rr6 d;
    public final AbstractList e;
    public final hv4 f;
    public final eo3 g;

    public hr6(hv4 hv4Var, eo3 eo3Var) {
        boolean z;
        rr6 rr6Var;
        this.a = hv4Var.b;
        this.c = hv4Var.c;
        if (hv4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        kv4 kv4Var = hv4Var.d;
        if (kv4Var != null) {
            rr6Var = eo3Var.B(kv4Var);
        } else {
            rr6Var = null;
        }
        this.d = rr6Var;
        this.e = new aw4(hv4Var.e, eo3Var);
        this.f = hv4Var;
        this.g = eo3Var;
    }

    public hr6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
