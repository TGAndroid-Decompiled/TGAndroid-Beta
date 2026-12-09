package defpackage;

import android.app.Activity;
public final class ph5 extends fa6 {
    public final qh5 O2;

    public ph5(qh5 qh5Var, qh5 qh5Var2, Activity activity, int i, int i2, iwb iwbVar) {
        super(i, i2, iwbVar, activity, qh5Var2);
        this.O2 = qh5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override
    public final void i0() {
        this.O2.C0 = false;
    }
}
