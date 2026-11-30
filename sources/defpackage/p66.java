package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class p66 extends LimitPreviewView {
    public final q66 q0;

    public p66(q66 q66Var, Context context, int i, int i2, int i3, float f, trb trbVar) {
        super(context, i, i2, i3, f, trbVar);
        this.q0 = q66Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
