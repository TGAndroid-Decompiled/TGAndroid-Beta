package defpackage;

import android.widget.FrameLayout;
public final class hma extends zc0 {
    public final byte M;
    public final FrameLayout N;

    public hma(FrameLayout frameLayout, ewb ewbVar, byte b) {
        super(ewbVar);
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
                ((jma) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((pma) frameLayout).a.invalidate();
                return;
        }
    }
}
