package defpackage;

import android.content.Context;
import android.view.View;
public final class eqb extends fn8 {
    public final fqb J3;

    public eqb(fqb fqbVar, Context context, ewb ewbVar, dn8 dn8Var, ua3 ua3Var) {
        super(context, ewbVar, dn8Var, ua3Var);
        this.J3 = fqbVar;
    }

    @Override
    public final void invalidate() {
        if (uu5.c) {
            uu5.b.add(this);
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
        if (uu5.c) {
            uu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
