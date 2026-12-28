package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class iz9 implements Runnable {
    public final byte a;
    public final jz9 b;

    public iz9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                jz9Var.requestLayout();
                return;
            default:
                kz9 kz9Var = jz9Var.S;
                OverScroller overScroller = jz9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -jz9Var.f();
                    float f4 = currY;
                    jz9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), nm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), nm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        jz9Var.l(f2, f, 380.0f);
                        return;
                    }
                    jz9Var.postOnAnimation(jz9Var.s);
                    return;
                }
                if (kz9Var.h0 + kz9Var.l0 < a.getCurrentActionBarHeight() + kz9Var.U.b && kz9Var.l0 > (-jz9Var.f())) {
                    jz9Var.l(-jz9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
