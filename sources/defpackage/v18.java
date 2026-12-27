package defpackage;

import android.app.Activity;
public final class v18 extends f8e {
    public final w18 x;

    public v18(w18 w18Var, Activity activity, krd krdVar) {
        super(activity, krdVar);
        this.x = w18Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(ord.u0(ord.F6, this.x.getResourceProvider()));
    }
}
