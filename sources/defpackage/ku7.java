package defpackage;

import android.app.Activity;
public final class ku7 extends cec {
    public final lu7 x;

    public ku7(lu7 lu7Var, Activity activity, yxb yxbVar) {
        super(activity, yxbVar);
        this.x = lu7Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(cyb.u0(cyb.F6, this.x.getResourceProvider()));
    }
}
