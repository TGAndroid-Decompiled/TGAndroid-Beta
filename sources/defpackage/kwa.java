package defpackage;

import android.widget.FrameLayout;
public final class kwa extends le0 {
    public final byte M;
    public final FrameLayout N;

    public kwa(FrameLayout frameLayout, z6c z6cVar, byte b) {
        super(z6cVar);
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
                ((mwa) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((twa) frameLayout).a.invalidate();
                return;
        }
    }
}
