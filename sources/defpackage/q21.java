package defpackage;

import android.widget.FrameLayout;
public final class q21 implements Runnable {
    public final byte a;
    public final b41 b;

    public q21(b41 b41Var, byte b) {
        this.a = b;
        this.b = b41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b41 b41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = b41Var.h;
                f31 f31Var = b41Var.e;
                x21 x21Var = b41Var.q;
                if (x21Var != null && !f31Var.top) {
                    x21Var.b(0.0f);
                    b41Var.q.c(b41Var);
                }
                f31Var.transitionRunningExit = false;
                f31Var.onExitTransitionEnd();
                f31Var.onHide();
                frameLayout.removeView(b41Var.f);
                frameLayout.removeOnLayoutChangeListener(b41Var.c);
                f31Var.onDetach();
                Runnable runnable = b41Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = b41Var.h;
                frameLayout2.removeView(b41Var.f);
                frameLayout2.removeOnLayoutChangeListener(b41Var.c);
                return;
            default:
                b41Var.b();
                return;
        }
    }
}
