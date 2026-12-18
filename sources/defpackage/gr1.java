package defpackage;

import android.animation.AnimatorSet;
import android.widget.FrameLayout;
public final class gr1 implements Runnable {
    public final byte a;
    public final zw1 b;

    public gr1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void run() {
        f22 f22Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                if (zw1Var.g3 == this && (f22Var = zw1Var.e1) != null && (frameLayout = zw1Var.f3) != null) {
                    f22Var.j(frameLayout, false, true);
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet = zw1Var.Ba;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zw1Var.Ba.start();
                    return;
                }
                return;
        }
    }
}
