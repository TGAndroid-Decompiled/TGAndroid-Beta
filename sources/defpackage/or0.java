package defpackage;

import org.telegram.ui.ActionBar.e;
public final class or0 {
    public final rr0 a;

    public or0(rr0 rr0Var) {
        this.a = rr0Var;
    }

    public final void a() {
        n05 n05Var;
        rr0 rr0Var = this.a;
        lr0 lr0Var = rr0Var.n;
        n05Var = ((e) rr0Var).glassEngine;
        n05Var.g();
        st stVar = rr0Var.c;
        if (stVar != null) {
            stVar.invalidate();
        }
        if (rr0Var.s == null) {
            hl.r(lr0Var);
            hl.e3(lr0Var, 300L);
        }
    }
}
