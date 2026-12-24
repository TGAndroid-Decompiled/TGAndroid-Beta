package defpackage;

import android.widget.FrameLayout;
public final class upa extends ad0 {
    public final byte M;
    public final FrameLayout N;

    public upa(FrameLayout frameLayout, k0c k0cVar, byte b) {
        super(k0cVar);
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
                ((wpa) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((dqa) frameLayout).a.invalidate();
                return;
        }
    }
}
