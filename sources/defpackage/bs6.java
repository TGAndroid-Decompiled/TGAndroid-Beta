package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class bs6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ls6 d;
    public final AbstractList e;
    public final bw4 f;
    public final xw4 g;

    public bs6(bw4 bw4Var, xw4 xw4Var) {
        boolean z;
        ls6 ls6Var;
        this.a = bw4Var.b;
        this.c = bw4Var.c;
        if (bw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ew4 ew4Var = bw4Var.d;
        if (ew4Var != null) {
            ls6Var = xw4Var.a(ew4Var);
        } else {
            ls6Var = null;
        }
        this.d = ls6Var;
        this.e = new uw4(bw4Var.e, xw4Var);
        this.f = bw4Var;
        this.g = xw4Var;
    }

    public bs6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
