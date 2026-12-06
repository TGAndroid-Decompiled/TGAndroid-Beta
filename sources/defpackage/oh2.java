package defpackage;

import android.app.Activity;
public final class oh2 extends z15 {
    public final wh2 i1;

    public oh2(wh2 wh2Var, Activity activity, wh2 wh2Var2) {
        super(activity, wh2Var2);
        this.i1 = wh2Var;
    }

    @Override
    public final void z0() {
        wh2 wh2Var = this.i1;
        wh2Var.getMessagesController().Q(wh2Var.getParentActivity(), wh2Var.n, wh2Var, new gf1(this, (byte) 26));
    }
}
