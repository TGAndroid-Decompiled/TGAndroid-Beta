package defpackage;

import android.widget.FrameLayout;
public final class e31 implements Runnable {
    public final byte a;
    public final o41 b;

    public e31(o41 o41Var, byte b) {
        this.a = b;
        this.b = o41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o41 o41Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = o41Var.h;
                t31 t31Var = o41Var.e;
                l31 l31Var = o41Var.q;
                if (l31Var != null && !t31Var.top) {
                    l31Var.b(0.0f);
                    o41Var.q.c(o41Var);
                }
                t31Var.transitionRunningExit = false;
                t31Var.onExitTransitionEnd();
                t31Var.onHide();
                frameLayout.removeView(o41Var.f);
                frameLayout.removeOnLayoutChangeListener(o41Var.c);
                t31Var.onDetach();
                Runnable runnable = o41Var.w;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                FrameLayout frameLayout2 = o41Var.h;
                frameLayout2.removeView(o41Var.f);
                frameLayout2.removeOnLayoutChangeListener(o41Var.c);
                return;
            default:
                o41Var.b();
                return;
        }
    }
}
