package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class lw3 extends Dialog {
    public final pv0 a;

    public lw3(pv0 pv0Var, Context context) {
        super(context);
        this.a = pv0Var;
    }

    @Override
    public final void dismiss() {
        mw3 mw3Var = (mw3) this.a.b;
        mw3Var.a.m(false);
        mw3Var.a.f();
    }
}
