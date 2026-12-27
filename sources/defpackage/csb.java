package defpackage;

import android.content.Context;
public final class csb extends hj6 {
    public final esb x0;

    public csb(esb esbVar, Context context, float f) {
        super(context, f);
        this.x0 = esbVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
