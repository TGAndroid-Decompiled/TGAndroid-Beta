package defpackage;

import android.content.Context;
public final class br0 extends fr0 {
    public final gr0 w;

    public br0(gr0 gr0Var, Context context) {
        super(gr0Var, context);
        this.w = gr0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        gr0 gr0Var = this.w;
        if (gr0Var.r.getVisibility() == 0) {
            gr0Var.x.f();
        }
        u6b u6bVar = gr0Var.E;
        if (u6bVar != null) {
            m9b m9bVar = this.e;
            if (m9bVar != null && m9bVar.C) {
                z = true;
            } else {
                z = false;
            }
            u6bVar.e(z, true);
        }
    }
}
