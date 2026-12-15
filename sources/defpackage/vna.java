package defpackage;

import android.widget.FrameLayout;
public final class vna extends ad0 {
    public final byte M;
    public final FrameLayout N;

    public vna(FrameLayout frameLayout, ayb aybVar, byte b) {
        super(aybVar);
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
                ((xna) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((doa) frameLayout).a.invalidate();
                return;
        }
    }
}
