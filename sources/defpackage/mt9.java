package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class mt9 implements Runnable {
    public final byte a;
    public final nt9 b;

    public mt9(nt9 nt9Var, byte b) {
        this.a = b;
        this.b = nt9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        nt9 nt9Var = this.b;
        switch (b) {
            case 0:
                nt9Var.requestLayout();
                return;
            default:
                ot9 ot9Var = nt9Var.P;
                OverScroller overScroller = nt9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -nt9Var.f();
                    float f4 = currY;
                    nt9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), gl.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), gl.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        nt9Var.l(f2, f, 380.0f);
                        return;
                    }
                    nt9Var.postOnAnimation(nt9Var.s);
                    return;
                }
                if (ot9Var.e0 + ot9Var.i0 < a.getCurrentActionBarHeight() + ot9Var.R.b && ot9Var.i0 > (-nt9Var.f())) {
                    nt9Var.l(-nt9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
