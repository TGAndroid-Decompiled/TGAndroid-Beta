package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class fx3 extends Dialog {
    public final zv0 a;

    public fx3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override
    public final void dismiss() {
        gx3 gx3Var = (gx3) this.a.b;
        gx3Var.a.m(false);
        gx3Var.a.f();
    }
}
