package defpackage;

import org.telegram.ui.ActionBar.e;
public final class os0 {
    public final rs0 a;

    public os0(rs0 rs0Var) {
        this.a = rs0Var;
    }

    public final void a() {
        o05 o05Var;
        rs0 rs0Var = this.a;
        ls0 ls0Var = rs0Var.n;
        o05Var = ((e) rs0Var).glassEngine;
        o05Var.g();
        su suVar = rs0Var.c;
        if (suVar != null) {
            suVar.invalidate();
        }
        if (rs0Var.s == null) {
            hm.r(ls0Var);
            hm.d3(ls0Var, 300L);
        }
    }
}
