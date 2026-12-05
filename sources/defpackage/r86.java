package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class r86 extends LimitPreviewView {
    public final s86 q0;

    public r86(s86 s86Var, Context context, int i, int i2, int i3, float f, hvb hvbVar) {
        super(context, i, i2, i3, f, hvbVar);
        this.q0 = s86Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
