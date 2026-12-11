package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class rw3 extends Dialog {
    public final zv0 a;

    public rw3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override
    public final void dismiss() {
        sw3 sw3Var = (sw3) this.a.b;
        sw3Var.a.m(false);
        sw3Var.a.f();
    }
}
