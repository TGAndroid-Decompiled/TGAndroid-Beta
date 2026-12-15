package defpackage;

import android.content.Context;
import android.view.View;
public final class pgb extends bf8 {
    public final qgb G3;

    public pgb(qgb qgbVar, Context context, gmb gmbVar, ze8 ze8Var, s83 s83Var) {
        super(context, gmbVar, ze8Var, s83Var);
        this.G3 = qgbVar;
    }

    @Override
    public final void invalidate() {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
