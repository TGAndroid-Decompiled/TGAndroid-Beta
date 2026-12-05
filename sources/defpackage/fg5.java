package defpackage;

import android.app.Activity;
public final class fg5 extends u86 {
    public final gg5 O2;

    public fg5(gg5 gg5Var, gg5 gg5Var2, Activity activity, int i, int i2, hvb hvbVar) {
        super(i, i2, hvbVar, activity, gg5Var2);
        this.O2 = gg5Var;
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
