package defpackage;

import android.app.Activity;
public final class a28 extends apc {
    public final b28 x;

    public a28(b28 b28Var, Activity activity, h8c h8cVar) {
        super(activity, h8cVar);
        this.x = b28Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(l8c.u0(l8c.F6, this.x.getResourceProvider()));
    }
}
