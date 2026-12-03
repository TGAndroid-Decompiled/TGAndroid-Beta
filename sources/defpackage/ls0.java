package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ls0 {
    public final os0 a;

    public ls0(os0 os0Var) {
        this.a = os0Var;
    }

    public final void a() {
        d25 d25Var;
        os0 os0Var = this.a;
        is0 is0Var = os0Var.n;
        d25Var = ((e) os0Var).glassEngine;
        d25Var.g();
        eu euVar = os0Var.c;
        if (euVar != null) {
            euVar.invalidate();
        }
        if (os0Var.s == null) {
            ol.r(is0Var);
            ol.e3(is0Var, 300L);
        }
    }
}
