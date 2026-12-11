package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class sy9 implements Runnable {
    public final byte a;
    public final ty9 b;

    public sy9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                ty9Var.requestLayout();
                return;
            default:
                uy9 uy9Var = ty9Var.P;
                OverScroller overScroller = ty9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -ty9Var.f();
                    float f4 = currY;
                    ty9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), am.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), am.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        ty9Var.l(f2, f, 380.0f);
                        return;
                    }
                    ty9Var.postOnAnimation(ty9Var.s);
                    return;
                }
                if (uy9Var.e0 + uy9Var.i0 < a.getCurrentActionBarHeight() + uy9Var.R.b && uy9Var.i0 > (-ty9Var.f())) {
                    ty9Var.l(-ty9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
