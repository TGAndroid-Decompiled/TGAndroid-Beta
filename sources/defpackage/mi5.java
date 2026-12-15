package defpackage;

import android.app.Activity;
public final class mi5 extends bb6 {
    public final ni5 O2;

    public mi5(ni5 ni5Var, ni5 ni5Var2, Activity activity, int i, int i2, yxb yxbVar) {
        super(i, i2, yxbVar, activity, ni5Var2);
        this.O2 = ni5Var;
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
