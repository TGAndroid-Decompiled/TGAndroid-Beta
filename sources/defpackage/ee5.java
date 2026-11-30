package defpackage;

import android.app.Activity;
public final class ee5 extends s66 {
    public final fe5 S2;

    public ee5(fe5 fe5Var, fe5 fe5Var2, Activity activity, int i, int i2, trb trbVar) {
        super(i, i2, trbVar, activity, fe5Var2);
        this.S2 = fe5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override
    public final void w() {
        this.S2.C0 = false;
    }
}
