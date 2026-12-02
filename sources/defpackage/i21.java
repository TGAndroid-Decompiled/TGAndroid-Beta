package defpackage;

import android.widget.FrameLayout;
public final class i21 implements Runnable {
    public final byte a;
    public final t31 b;

    public i21(t31 t31Var, byte b) {
        this.a = b;
        this.b = t31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t31 t31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = t31Var.h;
                x21 x21Var = t31Var.e;
                p21 p21Var = t31Var.q;
                if (p21Var != null && !x21Var.top) {
                    p21Var.b(0.0f);
                    t31Var.q.c(t31Var);
                }
                x21Var.transitionRunningExit = false;
                x21Var.onExitTransitionEnd();
                x21Var.onHide();
                frameLayout.removeView(t31Var.f);
                frameLayout.removeOnLayoutChangeListener(t31Var.c);
                x21Var.onDetach();
                Runnable runnable = t31Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = t31Var.h;
                frameLayout2.removeView(t31Var.f);
                frameLayout2.removeOnLayoutChangeListener(t31Var.c);
                return;
            default:
                t31Var.b();
                return;
        }
    }
}
