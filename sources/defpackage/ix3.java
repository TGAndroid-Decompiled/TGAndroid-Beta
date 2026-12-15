package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class ix3 extends Dialog {
    public final zv0 a;

    public ix3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override
    public final void dismiss() {
        jx3 jx3Var = (jx3) this.a.b;
        jx3Var.a.m(false);
        jx3Var.a.f();
    }
}
