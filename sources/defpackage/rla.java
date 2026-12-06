package defpackage;

import android.widget.FrameLayout;
public final class rla extends uc0 {
    public final byte M;
    public final FrameLayout N;

    public rla(FrameLayout frameLayout, nvb nvbVar, byte b) {
        super(nvbVar);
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
                ((tla) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((ama) frameLayout).a.invalidate();
                return;
        }
    }
}
