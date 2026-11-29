package defpackage;

import android.widget.FrameLayout;
public final class k21 implements Runnable {
    public final byte a;
    public final v31 b;

    public k21(v31 v31Var, byte b) {
        this.a = b;
        this.b = v31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v31 v31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = v31Var.h;
                z21 z21Var = v31Var.e;
                r21 r21Var = v31Var.q;
                if (r21Var != null && !z21Var.top) {
                    r21Var.b(0.0f);
                    v31Var.q.c(v31Var);
                }
                z21Var.transitionRunningExit = false;
                z21Var.onExitTransitionEnd();
                z21Var.onHide();
                frameLayout.removeView(v31Var.f);
                frameLayout.removeOnLayoutChangeListener(v31Var.c);
                z21Var.onDetach();
                Runnable runnable = v31Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = v31Var.h;
                frameLayout2.removeView(v31Var.f);
                frameLayout2.removeOnLayoutChangeListener(v31Var.c);
                return;
            default:
                v31Var.b();
                return;
        }
    }
}
