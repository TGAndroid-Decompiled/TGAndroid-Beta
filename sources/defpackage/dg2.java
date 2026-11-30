package defpackage;

import android.app.Activity;
public final class dg2 extends tz4 {
    public final lg2 m1;

    public dg2(lg2 lg2Var, Activity activity, lg2 lg2Var2) {
        super(activity, lg2Var2);
        this.m1 = lg2Var;
    }

    @Override
    public final void F0() {
        lg2 lg2Var = this.m1;
        lg2Var.getMessagesController().Q(lg2Var.getParentActivity(), lg2Var.n, lg2Var, new ce1(this, (byte) 26));
    }
}
