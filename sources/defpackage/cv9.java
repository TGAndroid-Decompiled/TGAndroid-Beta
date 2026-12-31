package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class cv9 implements Runnable {
    public final byte a;
    public final dv9 b;

    public cv9(dv9 dv9Var, byte b) {
        this.a = b;
        this.b = dv9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        dv9 dv9Var = this.b;
        switch (b) {
            case 0:
                dv9Var.requestLayout();
                return;
            default:
                ev9 ev9Var = dv9Var.S;
                OverScroller overScroller = dv9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -dv9Var.f();
                    float f4 = currY;
                    dv9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), pm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), pm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        dv9Var.l(f2, f, 380.0f);
                        return;
                    }
                    dv9Var.postOnAnimation(dv9Var.s);
                    return;
                }
                if (ev9Var.h0 + ev9Var.l0 < a.getCurrentActionBarHeight() + ev9Var.U.b && ev9Var.l0 > (-dv9Var.f())) {
                    dv9Var.l(-dv9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
