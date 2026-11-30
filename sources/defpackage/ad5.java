package defpackage;

import android.app.Activity;
public final class ad5 extends o56 {
    public final bd5 S2;

    public ad5(bd5 bd5Var, bd5 bd5Var2, Activity activity, int i, int i2, kqb kqbVar) {
        super(i, i2, kqbVar, activity, bd5Var2);
        this.S2 = bd5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override
    public final void x() {
        this.S2.C0 = false;
    }
}
