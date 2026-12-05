package defpackage;

import android.widget.FrameLayout;
public final class gla extends pc0 {
    public final byte M;
    public final FrameLayout N;

    public gla(FrameLayout frameLayout, hvb hvbVar, byte b) {
        super(hvbVar);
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
                ((ila) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((ola) frameLayout).a.invalidate();
                return;
        }
    }
}
