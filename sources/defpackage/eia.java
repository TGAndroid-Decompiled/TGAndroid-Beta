package defpackage;

import android.widget.FrameLayout;
public final class eia extends rb0 {
    public final byte M;
    public final FrameLayout N;

    public eia(FrameLayout frameLayout, trb trbVar, byte b) {
        super(trbVar);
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
                ((gia) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((mia) frameLayout).a.invalidate();
                return;
        }
    }
}
