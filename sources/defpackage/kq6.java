package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class kq6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uq6 d;
    public final AbstractList e;
    public final lu4 f;
    public final zh4 g;

    public kq6(lu4 lu4Var, zh4 zh4Var) {
        boolean z;
        uq6 uq6Var;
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
            uq6Var = zh4Var.M(ou4Var);
        } else {
            uq6Var = null;
        }
        this.d = uq6Var;
        this.e = new ev4(lu4Var.e, zh4Var);
        this.f = lu4Var;
        this.g = zh4Var;
    }

    public kq6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
