package defpackage;

import android.app.Activity;
public final class ik2 extends g95 {
    public final qk2 l1;

    public ik2(qk2 qk2Var, Activity activity, qk2 qk2Var2) {
        super(activity, qk2Var2);
        this.l1 = qk2Var;
    }

    @Override
    public final void A0() {
        qk2 qk2Var = this.l1;
        qk2Var.getMessagesController().Q(qk2Var.getParentActivity(), qk2Var.n, qk2Var, new af1(this, (byte) 28));
    }
}
