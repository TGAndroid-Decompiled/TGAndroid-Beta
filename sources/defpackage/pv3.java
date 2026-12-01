package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class pv3 extends Dialog {
    public final cv0 a;

    public pv3(cv0 cv0Var, Context context) {
        super(context);
        this.a = cv0Var;
    }

    @Override
    public final void dismiss() {
        qv3 qv3Var = (qv3) this.a.b;
        qv3Var.a.m(false);
        qv3Var.a.f();
    }
}
