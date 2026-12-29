package defpackage;

import android.content.Context;
import android.view.View;
public final class ngb extends tg8 {
    public final ogb J3;

    public ngb(ogb ogbVar, Context context, lmb lmbVar, rg8 rg8Var, y73 y73Var) {
        super(context, lmbVar, rg8Var, y73Var);
        this.J3 = ogbVar;
    }

    @Override
    public final void invalidate() {
        if (hp5.c) {
            hp5.b.add(this);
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
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
