package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ur6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final ds6 d;
    public final AbstractList e;
    public final wv4 f;
    public final bn3 g;

    public ur6(wv4 wv4Var, bn3 bn3Var) {
        boolean z;
        ds6 ds6Var;
        this.a = wv4Var.b;
        this.c = wv4Var.c;
        if (wv4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        zv4 zv4Var = wv4Var.d;
        if (zv4Var != null) {
            ds6Var = bn3Var.o(zv4Var);
        } else {
            ds6Var = null;
        }
        this.d = ds6Var;
        this.e = new pw4(wv4Var.e, bn3Var);
        this.f = wv4Var;
        this.g = bn3Var;
    }

    public ur6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
