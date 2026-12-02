package defpackage;

import android.content.Context;
public final class jsc extends zsb {
    public final ksc M;

    public jsc(ksc kscVar, Context context) {
        super(context);
        this.M = kscVar;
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
