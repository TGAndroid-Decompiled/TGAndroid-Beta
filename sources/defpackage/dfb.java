package defpackage;

import android.content.Context;
import android.view.View;
public final class dfb extends zd8 {
    public final efb F3;

    public dfb(efb efbVar, Context context, ukb ukbVar, xd8 xd8Var, e83 e83Var) {
        super(context, ukbVar, xd8Var, e83Var);
        this.F3 = efbVar;
    }

    @Override
    public final void invalidate() {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.F3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
