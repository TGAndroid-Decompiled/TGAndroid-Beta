package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class q17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final a27 d;
    public final AbstractList e;
    public final r25 f;
    public final up4 g;

    public q17(r25 r25Var, up4 up4Var) {
        boolean z;
        a27 a27Var;
        this.a = r25Var.b;
        this.c = r25Var.c;
        if (r25Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        u25 u25Var = r25Var.d;
        if (u25Var != null) {
            a27Var = up4Var.B(u25Var);
        } else {
            a27Var = null;
        }
        this.d = a27Var;
        this.e = new k35(r25Var.e, up4Var);
        this.f = r25Var;
        this.g = up4Var;
    }

    public q17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
