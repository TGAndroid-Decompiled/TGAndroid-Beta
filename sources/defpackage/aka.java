package defpackage;

import android.widget.FrameLayout;
public final class aka extends pc0 {
    public final byte M;
    public final FrameLayout N;

    public aka(FrameLayout frameLayout, stb stbVar, byte b) {
        super(stbVar);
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
                ((cka) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((ika) frameLayout).a.invalidate();
                return;
        }
    }
}
