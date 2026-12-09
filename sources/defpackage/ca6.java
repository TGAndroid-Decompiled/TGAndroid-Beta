package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ca6 extends LimitPreviewView {
    public final da6 q0;

    public ca6(da6 da6Var, Context context, int i, int i2, int i3, float f, iwb iwbVar) {
        super(context, i, i2, i3, f, iwbVar);
        this.q0 = da6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
