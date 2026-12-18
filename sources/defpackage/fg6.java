package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class fg6 extends LimitPreviewView {
    public final gg6 t0;

    public fg6(gg6 gg6Var, Context context, int i, int i2, int i3, float f, f6c f6cVar) {
        super(context, i, i2, i3, f, f6cVar);
        this.t0 = gg6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
