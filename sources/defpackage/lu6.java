package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class lu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final wu6 d;
    public final AbstractList e;
    public final kx4 f;
    public final pd3 g;

    public lu6(kx4 kx4Var, pd3 pd3Var) {
        boolean z;
        wu6 wu6Var;
        this.a = kx4Var.b;
        this.c = kx4Var.c;
        if (kx4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        nx4 nx4Var = kx4Var.d;
        if (nx4Var != null) {
            wu6Var = pd3Var.B(nx4Var);
        } else {
            wu6Var = null;
        }
        this.d = wu6Var;
        this.e = new fy4(kx4Var.e, pd3Var);
        this.f = kx4Var;
        this.g = pd3Var;
    }

    public lu6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
