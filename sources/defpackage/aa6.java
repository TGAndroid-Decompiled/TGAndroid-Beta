package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class aa6 extends LimitPreviewView {
    public final ba6 q0;

    public aa6(ba6 ba6Var, Context context, int i, int i2, int i3, float f, ewb ewbVar) {
        super(context, i, i2, i3, f, ewbVar);
        this.q0 = ba6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
