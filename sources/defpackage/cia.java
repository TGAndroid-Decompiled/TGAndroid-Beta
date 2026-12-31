package defpackage;

import android.widget.FrameLayout;
public final class cia extends nd0 {
    public final byte M;
    public final FrameLayout N;

    public cia(FrameLayout frameLayout, wue wueVar, byte b) {
        super(wueVar);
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
                ((eia) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((kia) frameLayout).a.invalidate();
                return;
        }
    }
}
