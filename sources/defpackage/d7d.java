package defpackage;

import android.content.Context;
public final class d7d extends l5c {
    public final e7d P;

    public d7d(e7d e7dVar, Context context) {
        super(context);
        this.P = e7dVar;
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
