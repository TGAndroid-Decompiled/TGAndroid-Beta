package defpackage;

import android.widget.FrameLayout;
public final class fha extends rc0 {
    public final byte M;
    public final FrameLayout N;

    public fha(FrameLayout frameLayout, wqb wqbVar, byte b) {
        super(wqbVar);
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
                ((hha) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((nha) frameLayout).a.invalidate();
                return;
        }
    }
}
