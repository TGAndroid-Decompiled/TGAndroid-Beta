package defpackage;

import android.app.Activity;
public final class aj5 extends qb6 {
    public final bj5 O2;

    public aj5(bj5 bj5Var, bj5 bj5Var2, Activity activity, int i, int i2, k0c k0cVar) {
        super(i, i2, k0cVar, activity, bj5Var2);
        this.O2 = bj5Var;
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
