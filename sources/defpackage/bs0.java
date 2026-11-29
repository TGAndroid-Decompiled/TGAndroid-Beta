package defpackage;

import android.content.Context;
public final class bs0 extends fs0 {
    public final gs0 w;

    public bs0(gs0 gs0Var, Context context) {
        super(gs0Var, context);
        this.w = gs0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        gs0 gs0Var = this.w;
        if (gs0Var.r.getVisibility() == 0) {
            gs0Var.x.f();
        }
        v5b v5bVar = gs0Var.E;
        if (v5bVar != null) {
            m8b m8bVar = this.e;
            if (m8bVar != null && m8bVar.C) {
                z = true;
            } else {
                z = false;
            }
            v5bVar.e(z, true);
        }
    }
}
