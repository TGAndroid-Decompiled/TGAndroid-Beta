package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class hh6 extends LimitPreviewView {
    public final ih6 t0;

    public hh6(ih6 ih6Var, Context context, int i, int i2, int i3, float f, krd krdVar) {
        super(context, i, i2, i3, f, krdVar);
        this.t0 = ih6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
