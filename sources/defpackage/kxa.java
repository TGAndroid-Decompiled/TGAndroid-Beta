package defpackage;

import android.widget.FrameLayout;
public final class kxa extends le0 {
    public final byte M;
    public final FrameLayout N;

    public kxa(FrameLayout frameLayout, h8c h8cVar, byte b) {
        super(h8cVar);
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
                ((mxa) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((uxa) frameLayout).a.invalidate();
                return;
        }
    }
}
