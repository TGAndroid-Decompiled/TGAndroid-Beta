package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class bq6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final lq6 d;
    public final AbstractList e;
    public final lu4 f;
    public final ci4 g;

    public bq6(lu4 lu4Var, ci4 ci4Var) {
        boolean z;
        lq6 lq6Var;
        this.a = lu4Var.b;
        this.c = lu4Var.c;
        if (lu4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        ou4 ou4Var = lu4Var.d;
        if (ou4Var != null) {
            lq6Var = ci4Var.M(ou4Var);
        } else {
            lq6Var = null;
        }
        this.d = lq6Var;
        this.e = new ev4(lu4Var.e, ci4Var);
        this.f = lu4Var;
        this.g = ci4Var;
    }

    public bq6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
