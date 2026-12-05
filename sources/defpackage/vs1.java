package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class vs1 implements Runnable {
    public final byte a;
    public final bw1 b;

    public vs1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        x02 x02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    bw1Var.ua.start();
                    return;
                }
                return;
            default:
                if (bw1Var.d3 == this && (x02Var = bw1Var.b1) != null && (frameLayout = bw1Var.c3) != null) {
                    x02Var.j(frameLayout, false, true);
                    return;
                }
                return;
        }
    }
}
