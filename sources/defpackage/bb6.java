package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class bb6 extends LimitPreviewView {
    public final cb6 q0;

    public bb6(cb6 cb6Var, Context context, int i, int i2, int i3, float f, cyb cybVar) {
        super(context, i, i2, i3, f, cybVar);
        this.q0 = cb6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
