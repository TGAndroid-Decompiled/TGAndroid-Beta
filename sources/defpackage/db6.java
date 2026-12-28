package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class db6 extends LimitPreviewView {
    public final eb6 t0;

    public db6(eb6 eb6Var, Context context, int i, int i2, int i3, float f, wie wieVar) {
        super(context, i, i2, i3, f, wieVar);
        this.t0 = eb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
