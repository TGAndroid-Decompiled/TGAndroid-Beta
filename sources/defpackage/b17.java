package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class b17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final l17 d;
    public final AbstractList e;
    public final p25 f;
    public final sp4 g;

    public b17(p25 p25Var, sp4 sp4Var) {
        boolean z;
        l17 l17Var;
        this.a = p25Var.b;
        this.c = p25Var.c;
        if (p25Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        s25 s25Var = p25Var.d;
        if (s25Var != null) {
            l17Var = sp4Var.B(s25Var);
        } else {
            l17Var = null;
        }
        this.d = l17Var;
        this.e = new i35(p25Var.e, sp4Var);
        this.f = p25Var;
        this.g = sp4Var;
    }

    public b17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
