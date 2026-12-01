package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class sv9 implements Runnable {
    public final byte a;
    public final tv9 b;

    public sv9(tv9 tv9Var, byte b) {
        this.a = b;
        this.b = tv9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        tv9 tv9Var = this.b;
        switch (b) {
            case 0:
                tv9Var.requestLayout();
                return;
            default:
                uv9 uv9Var = tv9Var.P;
                OverScroller overScroller = tv9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -tv9Var.f();
                    float f4 = currY;
                    tv9Var.k(f4);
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
                        tv9Var.l(f2, f, 380.0f);
                        return;
                    }
                    tv9Var.postOnAnimation(tv9Var.s);
                    return;
                }
                if (uv9Var.e0 + uv9Var.i0 < a.getCurrentActionBarHeight() + uv9Var.R.b && uv9Var.i0 > (-tv9Var.f())) {
                    tv9Var.l(-tv9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
