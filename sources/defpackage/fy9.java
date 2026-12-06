package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class fy9 implements Runnable {
    public final byte a;
    public final gy9 b;

    public fy9(gy9 gy9Var, byte b) {
        this.a = b;
        this.b = gy9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        gy9 gy9Var = this.b;
        switch (b) {
            case 0:
                gy9Var.requestLayout();
                return;
            default:
                hy9 hy9Var = gy9Var.P;
                OverScroller overScroller = gy9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -gy9Var.f();
                    float f4 = currY;
                    gy9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), ul.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), ul.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        gy9Var.l(f2, f, 380.0f);
                        return;
                    }
                    gy9Var.postOnAnimation(gy9Var.s);
                    return;
                }
                if (hy9Var.e0 + hy9Var.i0 < a.getCurrentActionBarHeight() + hy9Var.R.b && hy9Var.i0 > (-gy9Var.f())) {
                    gy9Var.l(-gy9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
