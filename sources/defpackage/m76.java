package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class m76 extends LimitPreviewView {
    public final n76 q0;

    public m76(n76 n76Var, Context context, int i, int i2, int i3, float f, ysb ysbVar) {
        super(context, i, i2, i3, f, ysbVar);
        this.q0 = n76Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
