package defpackage;

import android.widget.FrameLayout;
public final class cxa extends je0 {
    public final byte M;
    public final FrameLayout N;

    public cxa(FrameLayout frameLayout, krd krdVar, byte b) {
        super(krdVar);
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
                ((exa) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((lxa) frameLayout).a.invalidate();
                return;
        }
    }
}
