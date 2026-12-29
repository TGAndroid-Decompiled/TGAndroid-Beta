package defpackage;

import android.widget.FrameLayout;
public final class ooa extends sd0 {
    public final byte M;
    public final FrameLayout N;

    public ooa(FrameLayout frameLayout, ule uleVar, byte b) {
        super(uleVar);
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
                ((qoa) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((woa) frameLayout).a.invalidate();
                return;
        }
    }
}
