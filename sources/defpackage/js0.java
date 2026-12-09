package defpackage;

import android.content.Context;
public final class js0 extends ns0 {
    public final os0 w;

    public js0(os0 os0Var, Context context) {
        super(os0Var, context);
        this.w = os0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        os0 os0Var = this.w;
        if (os0Var.r.getVisibility() == 0) {
            os0Var.x.f();
        }
        kbb kbbVar = os0Var.E;
        if (kbbVar != null) {
            eeb eebVar = this.e;
            if (eebVar != null && eebVar.C) {
                z = true;
            } else {
                z = false;
            }
            kbbVar.e(z, true);
        }
    }
}
