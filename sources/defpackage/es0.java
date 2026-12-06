package defpackage;

import android.content.Context;
public final class es0 extends is0 {
    public final js0 w;

    public es0(js0 js0Var, Context context) {
        super(js0Var, context);
        this.w = js0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        js0 js0Var = this.w;
        if (js0Var.r.getVisibility() == 0) {
            js0Var.x.f();
        }
        pab pabVar = js0Var.E;
        if (pabVar != null) {
            idb idbVar = this.e;
            if (idbVar != null && idbVar.C) {
                z = true;
            } else {
                z = false;
            }
            pabVar.e(z, true);
        }
    }
}
