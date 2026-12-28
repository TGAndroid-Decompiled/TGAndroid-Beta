package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class lu6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final uu6 d;
    public final AbstractList e;
    public final ly4 f;
    public final mk4 g;

    public lu6(ly4 ly4Var, mk4 mk4Var) {
        boolean z;
        uu6 uu6Var;
        this.a = ly4Var.b;
        this.c = ly4Var.c;
        if (ly4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        oy4 oy4Var = ly4Var.d;
        if (oy4Var != null) {
            uu6Var = mk4Var.H1(oy4Var);
        } else {
            uu6Var = null;
        }
        this.d = uu6Var;
        this.e = new ez4(ly4Var.e, mk4Var);
        this.f = ly4Var;
        this.g = mk4Var;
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
