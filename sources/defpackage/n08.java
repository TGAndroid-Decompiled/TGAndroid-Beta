package defpackage;

import android.app.Activity;
public final class n08 extends wmc {
    public final o08 x;

    public n08(o08 o08Var, Activity activity, f6c f6cVar) {
        super(activity, f6cVar);
        this.x = o08Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(j6c.u0(j6c.F6, this.x.getResourceProvider()));
    }
}
