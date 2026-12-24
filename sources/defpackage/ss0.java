package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ss0 {
    public final vs0 a;

    public ss0(vs0 vs0Var) {
        this.a = vs0Var;
    }

    public final void a() {
        x45 x45Var;
        vs0 vs0Var = this.a;
        qs0 qs0Var = vs0Var.n;
        x45Var = ((e) vs0Var).glassEngine;
        x45Var.g();
        k9a k9aVar = vs0Var.c;
        if (k9aVar != null) {
            k9aVar.invalidate();
        }
        if (vs0Var.s == null) {
            bm.r(qs0Var);
            bm.h3(qs0Var, 300L);
        }
    }
}
