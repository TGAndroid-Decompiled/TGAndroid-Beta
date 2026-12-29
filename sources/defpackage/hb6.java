package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class hb6 extends LimitPreviewView {
    public final ib6 t0;

    public hb6(ib6 ib6Var, Context context, int i, int i2, int i3, float f, ule uleVar) {
        super(context, i, i2, i3, f, uleVar);
        this.t0 = ib6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
