package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class iu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final tu6 d;
    public final AbstractList e;
    public final hx4 f;
    public final pd3 g;

    public iu6(hx4 hx4Var, pd3 pd3Var) {
        boolean z;
        tu6 tu6Var;
        this.a = hx4Var.b;
        this.c = hx4Var.c;
        if (hx4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        kx4 kx4Var = hx4Var.d;
        if (kx4Var != null) {
            tu6Var = pd3Var.B(kx4Var);
        } else {
            tu6Var = null;
        }
        this.d = tu6Var;
        this.e = new cy4(hx4Var.e, pd3Var);
        this.f = hx4Var;
        this.g = pd3Var;
    }

    public iu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
