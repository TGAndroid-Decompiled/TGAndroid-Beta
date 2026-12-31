package defpackage;

import android.content.Context;
import android.view.View;
public final class j9b extends xb8 {
    public final k9b J3;

    public j9b(k9b k9bVar, Context context, efb efbVar, vb8 vb8Var, j63 j63Var) {
        super(context, efbVar, vb8Var, j63Var);
        this.J3 = k9bVar;
    }

    @Override
    public final void invalidate() {
        if (dm5.c) {
            dm5.b.add(this);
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
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
