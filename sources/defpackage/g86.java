package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class g86 extends LimitPreviewView {
    public final h86 q0;

    public g86(h86 h86Var, Context context, int i, int i2, int i3, float f, stb stbVar) {
        super(context, i, i2, i3, f, stbVar);
        this.q0 = h86Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
