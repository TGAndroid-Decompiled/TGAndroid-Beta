package defpackage;

import android.widget.FrameLayout;
public final class sma extends sd0 {
    public final byte M;
    public final FrameLayout N;

    public sma(FrameLayout frameLayout, wie wieVar, byte b) {
        super(wieVar);
        this.M = b;
        this.N = frameLayout;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.M;
        FrameLayout frameLayout = this.N;
        switch (b) {
            case 0:
                super.invalidateSelf();
                ((uma) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((bna) frameLayout).a.invalidate();
                return;
        }
    }
}
