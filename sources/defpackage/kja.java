package defpackage;

import android.widget.FrameLayout;
public final class kja extends bc0 {
    public final byte M;
    public final FrameLayout N;

    public kja(FrameLayout frameLayout, atb atbVar, byte b) {
        super(atbVar);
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
                ((mja) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((sja) frameLayout).a.invalidate();
                return;
        }
    }
}
