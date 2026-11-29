package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class ut9 implements Runnable {
    public final byte a;
    public final vt9 b;

    public ut9(vt9 vt9Var, byte b) {
        this.a = b;
        this.b = vt9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        vt9 vt9Var = this.b;
        switch (b) {
            case 0:
                vt9Var.requestLayout();
                return;
            default:
                wt9 wt9Var = vt9Var.P;
                OverScroller overScroller = vt9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -vt9Var.f();
                    float f4 = currY;
                    vt9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), hm.L(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), hm.L(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        vt9Var.l(f2, f, 380.0f);
                        return;
                    }
                    vt9Var.postOnAnimation(vt9Var.s);
                    return;
                }
                if (wt9Var.e0 + wt9Var.i0 < a.getCurrentActionBarHeight() + wt9Var.R.b && wt9Var.i0 > (-vt9Var.f())) {
                    vt9Var.l(-vt9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
