package defpackage;

import android.widget.FrameLayout;
public final class f41 implements Runnable {
    public final byte a;
    public final q51 b;

    public f41(q51 q51Var, byte b) {
        this.a = b;
        this.b = q51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q51 q51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = q51Var.h;
                u41 u41Var = q51Var.e;
                m41 m41Var = q51Var.q;
                if (m41Var != null && !u41Var.top) {
                    m41Var.b(0.0f);
                    q51Var.q.c(q51Var);
                }
                u41Var.transitionRunningExit = false;
                u41Var.onExitTransitionEnd();
                u41Var.onHide();
                frameLayout.removeView(q51Var.f);
                frameLayout.removeOnLayoutChangeListener(q51Var.c);
                u41Var.onDetach();
                Runnable runnable = q51Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = q51Var.h;
                frameLayout2.removeView(q51Var.f);
                frameLayout2.removeOnLayoutChangeListener(q51Var.c);
                return;
            default:
                q51Var.b();
                return;
        }
    }
}
