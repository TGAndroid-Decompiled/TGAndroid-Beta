package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class jw3 extends Dialog {
    public final ov0 a;

    public jw3(ov0 ov0Var, Context context) {
        super(context);
        this.a = ov0Var;
    }

    @Override
    public final void dismiss() {
        kw3 kw3Var = (kw3) this.a.b;
        kw3Var.a.m(false);
        kw3Var.a.f();
    }
}
