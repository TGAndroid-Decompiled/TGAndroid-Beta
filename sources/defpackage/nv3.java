package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class nv3 extends Dialog {
    public final qv0 a;

    public nv3(qv0 qv0Var, Context context) {
        super(context);
        this.a = qv0Var;
    }

    @Override
    public final void dismiss() {
        ov3 ov3Var = (ov3) this.a.b;
        ov3Var.a.k(false);
        ov3Var.a.e();
    }
}
