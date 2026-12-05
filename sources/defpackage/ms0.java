package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ms0 {
    public final ps0 a;

    public ms0(ps0 ps0Var) {
        this.a = ps0Var;
    }

    public final void a() {
        n25 n25Var;
        ps0 ps0Var = this.a;
        js0 js0Var = ps0Var.n;
        n25Var = ((e) ps0Var).glassEngine;
        n25Var.g();
        fu fuVar = ps0Var.c;
        if (fuVar != null) {
            fuVar.invalidate();
        }
        if (ps0Var.s == null) {
            pl.r(js0Var);
            pl.f3(js0Var, 300L);
        }
    }
}
