package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class ds1 implements Runnable {
    public final byte a;
    public final wx1 b;

    public ds1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        a32 a32Var;
        FrameLayout frameLayout;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                if (wx1Var.h3 == this && (a32Var = wx1Var.f1) != null && (frameLayout = wx1Var.g3) != null) {
                    a32Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = wx1Var.Da;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    wx1Var.Da.start();
                    return;
                }
                return;
        }
    }
}
