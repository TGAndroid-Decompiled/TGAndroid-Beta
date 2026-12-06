package defpackage;

import android.app.Activity;
public final class lg5 extends z86 {
    public final mg5 O2;

    public lg5(mg5 mg5Var, mg5 mg5Var2, Activity activity, int i, int i2, nvb nvbVar) {
        super(i, i2, nvbVar, activity, mg5Var2);
        this.O2 = mg5Var;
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
