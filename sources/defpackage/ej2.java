package defpackage;

import android.app.Activity;
public final class ej2 extends x75 {
    public final mj2 l1;

    public ej2(mj2 mj2Var, Activity activity, mj2 mj2Var2) {
        super(activity, mj2Var2);
        this.l1 = mj2Var;
    }

    @Override
    public final void y0() {
        mj2 mj2Var = this.l1;
        mj2Var.getMessagesController().Q(mj2Var.getParentActivity(), mj2Var.n, mj2Var, new wf1(this, (byte) 25));
    }
}
