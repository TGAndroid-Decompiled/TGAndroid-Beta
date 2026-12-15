package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class b0a implements Runnable {
    public final byte a;
    public final c0a b;

    public b0a(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        c0a c0aVar = this.b;
        switch (b) {
            case 0:
                c0aVar.requestLayout();
                return;
            default:
                d0a d0aVar = c0aVar.P;
                OverScroller overScroller = c0aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -c0aVar.f();
                    float f4 = currY;
                    c0aVar.k(f4);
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
                        c0aVar.l(f2, f, 380.0f);
                        return;
                    }
                    c0aVar.postOnAnimation(c0aVar.s);
                    return;
                }
                if (d0aVar.e0 + d0aVar.i0 < a.getCurrentActionBarHeight() + d0aVar.R.b && d0aVar.i0 > (-c0aVar.f())) {
                    c0aVar.l(-c0aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
