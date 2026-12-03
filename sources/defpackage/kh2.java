package defpackage;

import android.app.Activity;
public final class kh2 extends l15 {
    public final sh2 i1;

    public kh2(sh2 sh2Var, Activity activity, sh2 sh2Var2) {
        super(activity, sh2Var2);
        this.i1 = sh2Var;
    }

    @Override
    public final void z0() {
        sh2 sh2Var = this.i1;
        sh2Var.getMessagesController().Q(sh2Var.getParentActivity(), sh2Var.n, sh2Var, new se1(this, (byte) 27));
    }
}
