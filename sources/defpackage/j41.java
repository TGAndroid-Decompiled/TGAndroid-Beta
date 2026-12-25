package defpackage;

import android.widget.FrameLayout;
public final class j41 implements Runnable {
    public final byte a;
    public final u51 b;

    public j41(u51 u51Var, byte b) {
        this.a = b;
        this.b = u51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u51 u51Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = u51Var.h;
                y41 y41Var = u51Var.e;
                q41 q41Var = u51Var.q;
                if (q41Var != null && !y41Var.top) {
                    q41Var.b(0.0f);
                    u51Var.q.c(u51Var);
                }
                y41Var.transitionRunningExit = false;
                y41Var.onExitTransitionEnd();
                y41Var.onHide();
                frameLayout.removeView(u51Var.f);
                frameLayout.removeOnLayoutChangeListener(u51Var.c);
                y41Var.onDetach();
                Runnable runnable = u51Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = u51Var.h;
                frameLayout2.removeView(u51Var.f);
                frameLayout2.removeOnLayoutChangeListener(u51Var.c);
                return;
            default:
                u51Var.b();
                return;
        }
    }
}
