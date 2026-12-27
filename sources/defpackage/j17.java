package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class j17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final t17 d;
    public final AbstractList e;
    public final l25 f;
    public final h35 g;

    public j17(l25 l25Var, h35 h35Var) {
        boolean z;
        t17 t17Var;
        this.a = l25Var.b;
        this.c = l25Var.c;
        if (l25Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        o25 o25Var = l25Var.d;
        if (o25Var != null) {
            t17Var = h35Var.a(o25Var);
        } else {
            t17Var = null;
        }
        this.d = t17Var;
        this.e = new e35(l25Var.e, h35Var);
        this.f = l25Var;
        this.g = h35Var;
    }

    public j17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
