package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class qv3 extends Dialog {
    public final cv0 a;

    public qv3(cv0 cv0Var, Context context) {
        super(context);
        this.a = cv0Var;
    }

    @Override
    public final void dismiss() {
        rv3 rv3Var = (rv3) this.a.b;
        rv3Var.a.m(false);
        rv3Var.a.f();
    }
}
