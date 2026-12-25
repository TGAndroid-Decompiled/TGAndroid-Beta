package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class mh6 extends LimitPreviewView {
    public final nh6 t0;

    public mh6(nh6 nh6Var, Context context, int i, int i2, int i3, float f, z6c z6cVar) {
        super(context, i, i2, i3, f, z6cVar);
        this.t0 = nh6Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
