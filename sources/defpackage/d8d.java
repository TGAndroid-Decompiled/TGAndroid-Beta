package defpackage;

import android.content.Context;
public final class d8d extends g6c {
    public final f8d P;

    public d8d(f8d f8dVar, Context context) {
        super(context);
        this.P = f8dVar;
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
