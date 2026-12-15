package defpackage;

import android.widget.FrameLayout;
public final class una extends ad0 {
    public final byte M;
    public final FrameLayout N;

    public una(FrameLayout frameLayout, yxb yxbVar, byte b) {
        super(yxbVar);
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
                ((wna) frameLayout).a.invalidate();
                return;
            default:
                super.invalidateSelf();
                ((coa) frameLayout).a.invalidate();
                return;
        }
    }
}
