package defpackage;

import org.telegram.ui.ActionBar.e;
public final class or0 {
    public final rr0 a;

    public or0(rr0 rr0Var) {
        this.a = rr0Var;
    }

    public final void a() {
        sz4 sz4Var;
        rr0 rr0Var = this.a;
        lr0 lr0Var = rr0Var.n;
        sz4Var = ((e) rr0Var).glassEngine;
        sz4Var.g();
        st stVar = rr0Var.c;
        if (stVar != null) {
            stVar.invalidate();
        }
        if (rr0Var.s == null) {
            gl.r(lr0Var);
            gl.e3(lr0Var, 300L);
        }
    }
}
