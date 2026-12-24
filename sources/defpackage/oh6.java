package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class oh6 extends LimitPreviewView {
    public final ph6 t0;

    public oh6(ph6 ph6Var, Context context, int i, int i2, int i3, float f, h8c h8cVar) {
        super(context, i, i2, i3, f, h8cVar);
        this.t0 = ph6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
