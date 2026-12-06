package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class pw3 extends Dialog {
    public final uv0 a;

    public pw3(uv0 uv0Var, Context context) {
        super(context);
        this.a = uv0Var;
    }

    @Override
    public final void dismiss() {
        qw3 qw3Var = (qw3) this.a.b;
        qw3Var.a.m(false);
        qw3Var.a.f();
    }
}
