package defpackage;

import android.content.Context;
public final class mr0 extends qr0 {
    public final rr0 w;

    public mr0(rr0 rr0Var, Context context) {
        super(rr0Var, context);
        this.w = rr0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        rr0 rr0Var = this.w;
        if (rr0Var.r.getVisibility() == 0) {
            rr0Var.x.f();
        }
        w7b w7bVar = rr0Var.E;
        if (w7bVar != null) {
            nab nabVar = this.e;
            if (nabVar != null && nabVar.C) {
                z = true;
            } else {
                z = false;
            }
            w7bVar.e(z, true);
        }
    }
}
