package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class jq1 implements Runnable {
    public final byte a;
    public final gw1 b;

    public jq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run() {
        d12 d12Var;
        FrameLayout frameLayout;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                if (gw1Var.d3 == this && (d12Var = gw1Var.b1) != null && (frameLayout = gw1Var.c3) != null) {
                    d12Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = gw1Var.xa;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    gw1Var.xa.start();
                    return;
                }
                return;
        }
    }
}
