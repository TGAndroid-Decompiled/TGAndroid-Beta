package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class b1a implements Runnable {
    public final byte a;
    public final c1a b;

    public b1a(c1a c1aVar, byte b) {
        this.a = b;
        this.b = c1aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        c1a c1aVar = this.b;
        switch (b) {
            case 0:
                c1aVar.requestLayout();
                return;
            default:
                d1a d1aVar = c1aVar.S;
                OverScroller overScroller = c1aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -c1aVar.f();
                    float f4 = currY;
                    c1aVar.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), nm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), nm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        c1aVar.l(f2, f, 380.0f);
                        return;
                    }
                    c1aVar.postOnAnimation(c1aVar.s);
                    return;
                }
                if (d1aVar.h0 + d1aVar.l0 < a.getCurrentActionBarHeight() + d1aVar.U.b && d1aVar.l0 > (-c1aVar.f())) {
                    c1aVar.l(-c1aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
