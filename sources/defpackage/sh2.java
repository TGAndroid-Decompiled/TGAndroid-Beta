package defpackage;

import android.app.Activity;
public final class sh2 extends e35 {
    public final ai2 i1;

    public sh2(ai2 ai2Var, Activity activity, ai2 ai2Var2) {
        super(activity, ai2Var2);
        this.i1 = ai2Var;
    }

    @Override
    public final void z0() {
        ai2 ai2Var = this.i1;
        ai2Var.getMessagesController().Q(ai2Var.getParentActivity(), ai2Var.n, ai2Var, new cf1(this, (byte) 27));
    }
}
