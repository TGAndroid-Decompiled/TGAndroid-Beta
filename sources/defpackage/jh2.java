package defpackage;

import android.app.Activity;
public final class jh2 extends k15 {
    public final rh2 i1;

    public jh2(rh2 rh2Var, Activity activity, rh2 rh2Var2) {
        super(activity, rh2Var2);
        this.i1 = rh2Var;
    }

    @Override
    public final void z0() {
        rh2 rh2Var = this.i1;
        rh2Var.getMessagesController().Q(rh2Var.getParentActivity(), rh2Var.n, rh2Var, new re1(this, (byte) 27));
    }
}
