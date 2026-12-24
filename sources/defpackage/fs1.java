package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class fs1 implements Runnable {
    public final byte a;
    public final yx1 b;

    public fs1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        c32 c32Var;
        FrameLayout frameLayout;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                if (yx1Var.h3 == this && (c32Var = yx1Var.f1) != null && (frameLayout = yx1Var.g3) != null) {
                    c32Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = yx1Var.Da;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    yx1Var.Da.start();
                    return;
                }
                return;
        }
    }
}
