package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class uz3 extends Dialog {
    public final nw0 a;

    public uz3(nw0 nw0Var, Context context) {
        super(context);
        this.a = nw0Var;
    }

    @Override
    public final void dismiss() {
        vz3 vz3Var = (vz3) this.a.b;
        vz3Var.a.m(false);
        vz3Var.a.f();
    }
}
