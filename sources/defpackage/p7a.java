package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class p7a implements Runnable {
    public final byte a;
    public final q7a b;

    public p7a(q7a q7aVar, byte b) {
        this.a = b;
        this.b = q7aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        q7a q7aVar = this.b;
        switch (b) {
            case 0:
                q7aVar.requestLayout();
                return;
            default:
                r7a r7aVar = q7aVar.S;
                OverScroller overScroller = q7aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -q7aVar.f();
                    float f4 = currY;
                    q7aVar.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), cm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), cm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        q7aVar.l(f2, f, 380.0f);
                        return;
                    }
                    q7aVar.postOnAnimation(q7aVar.s);
                    return;
                }
                if (r7aVar.h0 + r7aVar.l0 < a.getCurrentActionBarHeight() + r7aVar.U.b && r7aVar.l0 > (-q7aVar.f())) {
                    q7aVar.l(-q7aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
