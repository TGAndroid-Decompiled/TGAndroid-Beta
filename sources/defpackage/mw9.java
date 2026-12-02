package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class mw9 implements Runnable {
    public final byte a;
    public final nw9 b;

    public mw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.requestLayout();
                return;
            default:
                ow9 ow9Var = nw9Var.P;
                OverScroller overScroller = nw9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -nw9Var.f();
                    float f4 = currY;
                    nw9Var.k(f4);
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
                        nw9Var.l(f2, f, 380.0f);
                        return;
                    }
                    nw9Var.postOnAnimation(nw9Var.s);
                    return;
                }
                if (ow9Var.e0 + ow9Var.i0 < a.getCurrentActionBarHeight() + ow9Var.R.b && ow9Var.i0 > (-nw9Var.f())) {
                    nw9Var.l(-nw9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
