package defpackage;

import org.telegram.ui.ActionBar.e;
public final class rs0 {
    public final us0 a;

    public rs0(us0 us0Var) {
        this.a = us0Var;
    }

    public final void a() {
        t25 t25Var;
        us0 us0Var = this.a;
        os0 os0Var = us0Var.n;
        t25Var = ((e) us0Var).glassEngine;
        t25Var.g();
        ku kuVar = us0Var.c;
        if (kuVar != null) {
            kuVar.invalidate();
        }
        if (us0Var.s == null) {
            ul.r(os0Var);
            ul.f3(os0Var, 300L);
        }
    }
}
