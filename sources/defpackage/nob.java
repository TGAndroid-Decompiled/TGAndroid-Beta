package defpackage;

import android.content.Context;
import android.view.View;
public final class nob extends xl8 {
    public final oob J3;

    public nob(oob oobVar, Context context, kub kubVar, vl8 vl8Var, y93 y93Var) {
        super(context, kubVar, vl8Var, y93Var);
        this.J3 = oobVar;
    }

    @Override
    public final void invalidate() {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
