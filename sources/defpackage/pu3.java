package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class pu3 extends Dialog {
    public final qu0 a;

    public pu3(qu0 qu0Var, Context context) {
        super(context);
        this.a = qu0Var;
    }

    @Override
    public final void dismiss() {
        qu3 qu3Var = (qu3) this.a.b;
        qu3Var.a.k(false);
        qu3Var.a.e();
    }
}
