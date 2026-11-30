package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class tu9 implements Runnable {
    public final byte a;
    public final uu9 b;

    public tu9(uu9 uu9Var, byte b) {
        this.a = b;
        this.b = uu9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        uu9 uu9Var = this.b;
        switch (b) {
            case 0:
                uu9Var.requestLayout();
                return;
            default:
                vu9 vu9Var = uu9Var.P;
                OverScroller overScroller = uu9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -uu9Var.f();
                    float f4 = currY;
                    uu9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), hl.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), hl.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        uu9Var.l(f2, f, 380.0f);
                        return;
                    }
                    uu9Var.postOnAnimation(uu9Var.s);
                    return;
                }
                if (vu9Var.e0 + vu9Var.i0 < a.getCurrentActionBarHeight() + vu9Var.R.b && vu9Var.i0 > (-uu9Var.f())) {
                    uu9Var.l(-uu9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
