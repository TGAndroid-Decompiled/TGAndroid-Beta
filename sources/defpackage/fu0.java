package defpackage;

import org.telegram.ui.ActionBar.e;
public final class fu0 {
    public final iu0 a;

    public fu0(iu0 iu0Var) {
        this.a = iu0Var;
    }

    public final void a() {
        ea5 ea5Var;
        iu0 iu0Var = this.a;
        du0 du0Var = iu0Var.n;
        ea5Var = ((e) iu0Var).glassEngine;
        ea5Var.g();
        pga pgaVar = iu0Var.c;
        if (pgaVar != null) {
            pgaVar.invalidate();
        }
        if (iu0Var.s == null) {
            an.r(du0Var);
            an.i3(du0Var, 300L);
        }
    }
}
