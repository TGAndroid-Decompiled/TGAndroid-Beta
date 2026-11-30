package defpackage;

import android.content.Context;
import android.view.View;
public final class j9b extends m88 {
    public final k9b P3;

    public j9b(k9b k9bVar, Context context, cfb cfbVar, k88 k88Var, g63 g63Var) {
        super(context, cfbVar, k88Var, g63Var);
        this.P3 = k9bVar;
    }

    @Override
    public final boolean C0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.P3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
