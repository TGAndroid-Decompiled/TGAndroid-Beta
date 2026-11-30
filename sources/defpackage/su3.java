package defpackage;

import android.app.Dialog;
import android.content.Context;
public final class su3 extends Dialog {
    public final qu0 a;

    public su3(qu0 qu0Var, Context context) {
        super(context);
        this.a = qu0Var;
    }

    @Override
    public final void dismiss() {
        tu3 tu3Var = (tu3) this.a.b;
        tu3Var.a.k(false);
        tu3Var.a.e();
    }
}
