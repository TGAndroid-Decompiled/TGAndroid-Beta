package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class a14 extends Dialog {
    public final lx0 a;

    public a14(lx0 lx0Var, Context context) {
        super(context);
        this.a = lx0Var;
    }

    @Override
    public final void dismiss() {
        b14 b14Var = (b14) this.a.b;
        b14Var.a.m(false);
        b14Var.a.f();
    }
}
