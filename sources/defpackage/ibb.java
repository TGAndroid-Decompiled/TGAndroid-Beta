package defpackage;

import android.content.Context;
public final class ibb extends s96 {
    public final kbb x0;

    public ibb(kbb kbbVar, Context context, float f) {
        super(context, f);
        this.x0 = kbbVar;
    }

    @Override
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
