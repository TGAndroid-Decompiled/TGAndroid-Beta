package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ju0 {
    public final mu0 a;

    public ju0(mu0 mu0Var) {
        this.a = mu0Var;
    }

    public final void a() {
        ia5 ia5Var;
        mu0 mu0Var = this.a;
        hu0 hu0Var = mu0Var.n;
        ia5Var = ((e) mu0Var).glassEngine;
        ia5Var.g();
        xfa xfaVar = mu0Var.c;
        if (xfaVar != null) {
            xfaVar.invalidate();
        }
        if (mu0Var.s == null) {
            cn.r(hu0Var);
            cn.h3(hu0Var, 300L);
        }
    }
}
