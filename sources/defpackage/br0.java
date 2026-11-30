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
        o5b o5bVar = gr0Var.E;
        if (o5bVar != null) {
            f8b f8bVar = this.e;
            if (f8bVar != null && f8bVar.C) {
                z = true;
            } else {
                z = false;
            }
            o5bVar.e(z, true);
        }
    }
}
