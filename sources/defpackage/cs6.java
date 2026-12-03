package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class cs6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ms6 d;
    public final AbstractList e;
    public final cw4 f;
    public final yw4 g;

    public cs6(cw4 cw4Var, yw4 yw4Var) {
        boolean z;
        ms6 ms6Var;
        this.a = cw4Var.b;
        this.c = cw4Var.c;
        if (cw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        fw4 fw4Var = cw4Var.d;
        if (fw4Var != null) {
            ms6Var = yw4Var.a(fw4Var);
        } else {
            ms6Var = null;
        }
        this.d = ms6Var;
        this.e = new vw4(cw4Var.e, yw4Var);
        this.f = cw4Var;
        this.g = yw4Var;
    }

    public cs6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
