package defpackage;

import android.content.Context;
import android.view.View;
public final class lqb extends jn8 {
    public final mqb J3;

    public lqb(mqb mqbVar, Context context, lwb lwbVar, hn8 hn8Var, cb3 cb3Var) {
        super(context, lwbVar, hn8Var, cb3Var);
        this.J3 = mqbVar;
    }

    @Override
    public final void invalidate() {
        if (dv5.c) {
            dv5.b.add(this);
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
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
