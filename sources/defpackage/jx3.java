package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class jx3 extends Dialog {
    public final vv0 a;

    public jx3(vv0 vv0Var, Context context) {
        super(context);
        this.a = vv0Var;
    }

    @Override
    public final void dismiss() {
        kx3 kx3Var = (kx3) this.a.b;
        kx3Var.a.m(false);
        kx3Var.a.f();
    }
}
