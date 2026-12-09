package defpackage;

import android.widget.FrameLayout;
public final class oma extends zc0 {
    public final byte M;
    public final FrameLayout N;

    public oma(FrameLayout frameLayout, iwb iwbVar, byte b) {
        super(iwbVar);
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
                ((qma) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((wma) frameLayout).a.invalidate();
                return;
        }
    }
}
