package defpackage;

import android.widget.FrameLayout;
public final class l41 implements Runnable {
    public final byte a;
    public final w51 b;

    public l41(w51 w51Var, byte b) {
        this.a = b;
        this.b = w51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w51 w51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = w51Var.h;
                a51 a51Var = w51Var.e;
                s41 s41Var = w51Var.q;
                if (s41Var != null && !a51Var.top) {
                    s41Var.b(0.0f);
                    w51Var.q.c(w51Var);
                }
                a51Var.transitionRunningExit = false;
                a51Var.onExitTransitionEnd();
                a51Var.onHide();
                frameLayout.removeView(w51Var.f);
                frameLayout.removeOnLayoutChangeListener(w51Var.c);
                a51Var.onDetach();
                Runnable runnable = w51Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = w51Var.h;
                frameLayout2.removeView(w51Var.f);
                frameLayout2.removeOnLayoutChangeListener(w51Var.c);
                return;
            default:
                w51Var.b();
                return;
        }
    }
}
