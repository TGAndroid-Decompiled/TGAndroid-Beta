package defpackage;

import android.content.Context;
public final class p9d extends n7c {
    public final r9d P;

    public p9d(r9d r9dVar, Context context) {
        super(context);
        this.P = r9dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.P.b();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
