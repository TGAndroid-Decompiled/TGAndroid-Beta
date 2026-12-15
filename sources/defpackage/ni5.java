package defpackage;

import android.app.Activity;
public final class ni5 extends cb6 {
    public final oi5 O2;

    public ni5(oi5 oi5Var, oi5 oi5Var2, Activity activity, int i, int i2, ayb aybVar) {
        super(i, i2, aybVar, activity, oi5Var2);
        this.O2 = oi5Var;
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
