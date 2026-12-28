package defpackage;

import android.widget.FrameLayout;
public final class d31 implements Runnable {
    public final byte a;
    public final n41 b;

    public d31(n41 n41Var, byte b) {
        this.a = b;
        this.b = n41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n41 n41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = n41Var.h;
                s31 s31Var = n41Var.e;
                k31 k31Var = n41Var.q;
                if (k31Var != null && !s31Var.top) {
                    k31Var.b(0.0f);
                    n41Var.q.c(n41Var);
                }
                s31Var.transitionRunningExit = false;
                s31Var.onExitTransitionEnd();
                s31Var.onHide();
                frameLayout.removeView(n41Var.f);
                frameLayout.removeOnLayoutChangeListener(n41Var.c);
                s31Var.onDetach();
                Runnable runnable = n41Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = n41Var.h;
                frameLayout2.removeView(n41Var.f);
                frameLayout2.removeOnLayoutChangeListener(n41Var.c);
                return;
            default:
                n41Var.b();
                return;
        }
    }
}
