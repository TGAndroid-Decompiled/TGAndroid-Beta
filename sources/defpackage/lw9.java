package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class lw9 implements Runnable {
    public final byte a;
    public final mw9 b;

    public lw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.requestLayout();
                return;
            default:
                nw9 nw9Var = mw9Var.P;
                OverScroller overScroller = mw9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -mw9Var.f();
                    float f4 = currY;
                    mw9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), ol.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), ol.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        mw9Var.l(f2, f, 380.0f);
                        return;
                    }
                    mw9Var.postOnAnimation(mw9Var.s);
                    return;
                }
                if (nw9Var.e0 + nw9Var.i0 < a.getCurrentActionBarHeight() + nw9Var.R.b && nw9Var.i0 > (-mw9Var.f())) {
                    mw9Var.l(-mw9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
