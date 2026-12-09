package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class tw3 extends Dialog {
    public final zv0 a;

    public tw3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override
    public final void dismiss() {
        uw3 uw3Var = (uw3) this.a.b;
        uw3Var.a.m(false);
        uw3Var.a.f();
    }
}
