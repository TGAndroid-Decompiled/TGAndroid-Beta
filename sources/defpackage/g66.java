package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class g66 extends LimitPreviewView {
    public final h66 q0;

    public g66(h66 h66Var, Context context, int i, int i2, int i3, float f, wqb wqbVar) {
        super(context, i, i2, i3, f, wqbVar);
        this.q0 = h66Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
