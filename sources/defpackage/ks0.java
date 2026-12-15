package defpackage;

import android.content.Context;
public final class ks0 extends os0 {
    public final ps0 w;

    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        wcb wcbVar = ps0Var.E;
        if (wcbVar != null) {
            ofb ofbVar = this.e;
            if (ofbVar != null && ofbVar.C) {
                z = true;
            } else {
                z = false;
            }
            wcbVar.e(z, true);
        }
    }
}
