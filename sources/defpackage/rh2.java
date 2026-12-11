package defpackage;

import android.app.Activity;
public final class rh2 extends e35 {
    public final zh2 i1;

    public rh2(zh2 zh2Var, Activity activity, zh2 zh2Var2) {
        super(activity, zh2Var2);
        this.i1 = zh2Var;
    }

    @Override
    public final void z0() {
        zh2 zh2Var = this.i1;
        zh2Var.getMessagesController().Q(zh2Var.getParentActivity(), zh2Var.n, zh2Var, new bf1(this, (byte) 27));
    }
}
