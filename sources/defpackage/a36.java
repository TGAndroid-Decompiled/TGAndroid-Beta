package defpackage;

import android.os.Bundle;
public final class a36 extends m71 {
    public final bm3 f;

    public a36(Bundle bundle, bm3 bm3Var) {
        super(bundle);
        this.f = bm3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
