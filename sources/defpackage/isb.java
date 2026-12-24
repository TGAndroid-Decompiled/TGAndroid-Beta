package defpackage;

import android.content.Context;
public final class isb extends nj6 {
    public final ksb x0;

    public isb(ksb ksbVar, Context context, float f) {
        super(context, f);
        this.x0 = ksbVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
