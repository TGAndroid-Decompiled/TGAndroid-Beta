package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class lt6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final vt6 d;
    public final AbstractList e;
    public final sw4 f;
    public final w64 g;

    public lt6(sw4 sw4Var, w64 w64Var) {
        boolean z;
        vt6 vt6Var;
        this.a = sw4Var.b;
        this.c = sw4Var.c;
        if (sw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        vw4 vw4Var = sw4Var.d;
        if (vw4Var != null) {
            vt6Var = w64Var.M(vw4Var);
        } else {
            vt6Var = null;
        }
        this.d = vt6Var;
        this.e = new mx4(sw4Var.e, w64Var);
        this.f = sw4Var;
        this.g = w64Var;
    }

    public lt6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
