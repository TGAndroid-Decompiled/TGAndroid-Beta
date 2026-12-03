package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class f86 extends LimitPreviewView {
    public final g86 q0;

    public f86(g86 g86Var, Context context, int i, int i2, int i3, float f, rtb rtbVar) {
        super(context, i, i2, i3, f, rtbVar);
        this.q0 = g86Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
