package defpackage;

import android.content.Context;
public final class ouc extends lvb {
    public final puc M;

    public ouc(puc pucVar, Context context) {
        super(context);
        this.M = pucVar;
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
