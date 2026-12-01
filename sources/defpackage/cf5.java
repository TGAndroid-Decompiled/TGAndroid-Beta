package defpackage;

import android.app.Activity;
public final class cf5 extends o76 {
    public final df5 O2;

    public cf5(df5 df5Var, df5 df5Var2, Activity activity, int i, int i2, vsb vsbVar) {
        super(i, i2, vsbVar, activity, df5Var2);
        this.O2 = df5Var;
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
