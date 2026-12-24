package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class c14 extends Dialog {
    public final mx0 a;

    public c14(mx0 mx0Var, Context context) {
        super(context);
        this.a = mx0Var;
    }

    @Override
    public final void dismiss() {
        d14 d14Var = (d14) this.a.b;
        d14Var.a.m(false);
        d14Var.a.f();
    }
}
