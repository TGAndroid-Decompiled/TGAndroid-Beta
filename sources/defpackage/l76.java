package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class l76 extends LimitPreviewView {
    public final m76 q0;

    public l76(m76 m76Var, Context context, int i, int i2, int i3, float f, vsb vsbVar) {
        super(context, i, i2, i3, f, vsbVar);
        this.q0 = m76Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
