package defpackage;

import android.widget.FrameLayout;
public final class gja extends bc0 {
    public final byte M;
    public final FrameLayout N;

    public gja(FrameLayout frameLayout, vsb vsbVar, byte b) {
        super(vsbVar);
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
                ((ija) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((oja) frameLayout).a.invalidate();
                return;
        }
    }
}
