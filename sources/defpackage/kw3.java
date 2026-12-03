package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class kw3 extends Dialog {
    public final pv0 a;

    public kw3(pv0 pv0Var, Context context) {
        super(context);
        this.a = pv0Var;
    }

    @Override
    public final void dismiss() {
        lw3 lw3Var = (lw3) this.a.b;
        lw3Var.a.m(false);
        lw3Var.a.f();
    }
}
