package defpackage;

import android.widget.FrameLayout;
public final class jja extends bc0 {
    public final byte M;
    public final FrameLayout N;

    public jja(FrameLayout frameLayout, ysb ysbVar, byte b) {
        super(ysbVar);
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
                ((lja) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((rja) frameLayout).a.invalidate();
                return;
        }
    }
}
