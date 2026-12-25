package defpackage;

import android.app.Activity;
public final class m18 extends tnc {
    public final n18 x;

    public m18(n18 n18Var, Activity activity, z6c z6cVar) {
        super(activity, z6cVar);
        this.x = n18Var;
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(d7c.u0(d7c.F6, this.x.getResourceProvider()));
    }
}
