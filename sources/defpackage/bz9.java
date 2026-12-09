package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class bz9 implements Runnable {
    public final byte a;
    public final cz9 b;

    public bz9(cz9 cz9Var, byte b) {
        this.a = b;
        this.b = cz9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        cz9 cz9Var = this.b;
        switch (b) {
            case 0:
                cz9Var.requestLayout();
                return;
            default:
                dz9 dz9Var = cz9Var.P;
                OverScroller overScroller = cz9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -cz9Var.f();
                    float f4 = currY;
                    cz9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        cz9Var.l(f2, f, 380.0f);
                        return;
                    }
                    cz9Var.postOnAnimation(cz9Var.s);
                    return;
                }
                if (dz9Var.e0 + dz9Var.i0 < a.getCurrentActionBarHeight() + dz9Var.R.b && dz9Var.i0 > (-cz9Var.f())) {
                    cz9Var.l(-cz9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
