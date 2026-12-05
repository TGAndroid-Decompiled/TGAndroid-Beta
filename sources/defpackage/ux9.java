package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class ux9 implements Runnable {
    public final byte a;
    public final vx9 b;

    public ux9(vx9 vx9Var, byte b) {
        this.a = b;
        this.b = vx9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        vx9 vx9Var = this.b;
        switch (b) {
            case 0:
                vx9Var.requestLayout();
                return;
            default:
                wx9 wx9Var = vx9Var.P;
                OverScroller overScroller = vx9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -vx9Var.f();
                    float f4 = currY;
                    vx9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), pl.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), pl.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        vx9Var.l(f2, f, 380.0f);
                        return;
                    }
                    vx9Var.postOnAnimation(vx9Var.s);
                    return;
                }
                if (wx9Var.e0 + wx9Var.i0 < a.getCurrentActionBarHeight() + wx9Var.R.b && wx9Var.i0 > (-vx9Var.f())) {
                    vx9Var.l(-vx9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
