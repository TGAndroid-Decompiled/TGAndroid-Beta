package defpackage;

import android.app.Activity;
public final class bi2 extends t35 {
    public final ji2 i1;

    public bi2(ji2 ji2Var, Activity activity, ji2 ji2Var2) {
        super(activity, ji2Var2);
        this.i1 = ji2Var;
    }

    @Override
    public final void z0() {
        ji2 ji2Var = this.i1;
        ji2Var.getMessagesController().Q(ji2Var.getParentActivity(), ji2Var.n, ji2Var, new ff1(this, (byte) 26));
    }
}
