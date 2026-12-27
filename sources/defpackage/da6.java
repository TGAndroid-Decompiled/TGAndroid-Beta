package defpackage;

import android.os.Bundle;
public final class da6 extends a91 {
    public final zp3 f;

    public da6(Bundle bundle, zp3 zp3Var) {
        super(bundle);
        this.f = zp3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
