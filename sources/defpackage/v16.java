package defpackage;

import android.os.Bundle;
public final class v16 extends h71 {
    public final xl3 f;

    public v16(Bundle bundle, xl3 xl3Var) {
        super(bundle);
        this.f = xl3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
