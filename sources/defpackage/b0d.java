package defpackage;

import android.content.Context;
public final class b0d extends qzb {
    public final c0d M;

    public b0d(c0d c0dVar, Context context) {
        super(context);
        this.M = c0dVar;
    }

    @Override
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
