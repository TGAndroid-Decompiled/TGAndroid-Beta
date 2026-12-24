package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nb6 extends LimitPreviewView {
    public final ob6 q0;

    public nb6(ob6 ob6Var, Context context, int i, int i2, int i3, float f, k0c k0cVar) {
        super(context, i, i2, i3, f, k0cVar);
        this.q0 = ob6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
