package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ir6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final sr6 d;
    public final AbstractList e;
    public final iv4 f;
    public final fo3 g;

    public ir6(iv4 iv4Var, fo3 fo3Var) {
        boolean z;
        sr6 sr6Var;
        this.a = iv4Var.b;
        this.c = iv4Var.c;
        if (iv4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        lv4 lv4Var = iv4Var.d;
        if (lv4Var != null) {
            sr6Var = fo3Var.B(lv4Var);
        } else {
            sr6Var = null;
        }
        this.d = sr6Var;
        this.e = new bw4(iv4Var.e, fo3Var);
        this.f = iv4Var;
        this.g = fo3Var;
    }

    public ir6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
