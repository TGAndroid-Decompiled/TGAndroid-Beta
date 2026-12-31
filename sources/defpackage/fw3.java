package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class fw3 extends Dialog {
    public final wv0 a;

    public fw3(wv0 wv0Var, Context context) {
        super(context);
        this.a = wv0Var;
    }

    @Override
    public final void dismiss() {
        gw3 gw3Var = (gw3) this.a.b;
        gw3Var.a.m(false);
        gw3Var.a.f();
    }
}
