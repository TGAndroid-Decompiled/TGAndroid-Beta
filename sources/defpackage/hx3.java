package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class hx3 extends Dialog {
    public final zv0 a;

    public hx3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override
    public final void dismiss() {
        ix3 ix3Var = (ix3) this.a.b;
        ix3Var.a.m(false);
        ix3Var.a.f();
    }
}
