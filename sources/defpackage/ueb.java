package defpackage;

import android.content.Context;
import android.view.View;
public final class ueb extends bf8 {
    public final veb J3;

    public ueb(veb vebVar, Context context, qkb qkbVar, ze8 ze8Var, x73 x73Var) {
        super(context, qkbVar, ze8Var, x73Var);
        this.J3 = vebVar;
    }

    @Override
    public final void invalidate() {
        if (fp5.c) {
            fp5.b.add(this);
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
        if (fp5.c) {
            fp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
