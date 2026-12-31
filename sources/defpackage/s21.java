package defpackage;

import android.widget.FrameLayout;
public final class s21 implements Runnable {
    public final byte a;
    public final c41 b;

    public s21(c41 c41Var, byte b) {
        this.a = b;
        this.b = c41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c41 c41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = c41Var.h;
                h31 h31Var = c41Var.e;
                z21 z21Var = c41Var.q;
                if (z21Var != null && !h31Var.top) {
                    z21Var.b(0.0f);
                    c41Var.q.c(c41Var);
                }
                h31Var.transitionRunningExit = false;
                h31Var.onExitTransitionEnd();
                h31Var.onHide();
                frameLayout.removeView(c41Var.f);
                frameLayout.removeOnLayoutChangeListener(c41Var.c);
                h31Var.onDetach();
                Runnable runnable = c41Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = c41Var.h;
                frameLayout2.removeView(c41Var.f);
                frameLayout2.removeOnLayoutChangeListener(c41Var.c);
                return;
            default:
                c41Var.b();
                return;
        }
    }
}
