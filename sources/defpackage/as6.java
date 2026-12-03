package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class as6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ks6 d;
    public final AbstractList e;
    public final aw4 f;
    public final ww4 g;

    public as6(aw4 aw4Var, ww4 ww4Var) {
        boolean z;
        ks6 ks6Var;
        this.a = aw4Var.b;
        this.c = aw4Var.c;
        if (aw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        dw4 dw4Var = aw4Var.d;
        if (dw4Var != null) {
            ks6Var = ww4Var.a(dw4Var);
        } else {
            ks6Var = null;
        }
        this.d = ks6Var;
        this.e = new tw4(aw4Var.e, ww4Var);
        this.f = aw4Var;
        this.g = ww4Var;
    }

    public as6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
