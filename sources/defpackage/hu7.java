package defpackage;

import android.app.Activity;
public final class hu7 extends vdc {
    public final iu7 x;

    public hu7(iu7 iu7Var, Activity activity, rxb rxbVar) {
        super(activity, rxbVar);
        this.x = iu7Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(vxb.u0(vxb.F6, this.x.getResourceProvider()));
    }
}
