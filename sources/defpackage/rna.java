package defpackage;

import android.widget.FrameLayout;
public final class rna extends ad0 {
    public final byte M;
    public final FrameLayout N;

    public rna(FrameLayout frameLayout, rxb rxbVar, byte b) {
        super(rxbVar);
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
                ((tna) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((zna) frameLayout).a.invalidate();
                return;
        }
    }
}
