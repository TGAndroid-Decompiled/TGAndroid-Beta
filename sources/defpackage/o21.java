package defpackage;

import android.widget.FrameLayout;
public final class o21 implements Runnable {
    public final byte a;
    public final z31 b;

    public o21(z31 z31Var, byte b) {
        this.a = b;
        this.b = z31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z31 z31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = z31Var.h;
                d31 d31Var = z31Var.e;
                v21 v21Var = z31Var.q;
                if (v21Var != null && !d31Var.top) {
                    v21Var.b(0.0f);
                    z31Var.q.c(z31Var);
                }
                d31Var.transitionRunningExit = false;
                d31Var.onExitTransitionEnd();
                d31Var.onHide();
                frameLayout.removeView(z31Var.f);
                frameLayout.removeOnLayoutChangeListener(z31Var.c);
                d31Var.onDetach();
                Runnable runnable = z31Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = z31Var.h;
                frameLayout2.removeView(z31Var.f);
                frameLayout2.removeOnLayoutChangeListener(z31Var.c);
                return;
            default:
                z31Var.b();
                return;
        }
    }
}
