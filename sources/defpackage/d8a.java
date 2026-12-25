package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class d8a implements Runnable {
    public final byte a;
    public final e8a b;

    public d8a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.requestLayout();
                return;
            default:
                f8a f8aVar = e8aVar.S;
                OverScroller overScroller = e8aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -e8aVar.f();
                    float f4 = currY;
                    e8aVar.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), cn.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), cn.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        e8aVar.l(f2, f, 380.0f);
                        return;
                    }
                    e8aVar.postOnAnimation(e8aVar.s);
                    return;
                }
                if (f8aVar.h0 + f8aVar.l0 < a.getCurrentActionBarHeight() + f8aVar.U.b && f8aVar.l0 > (-e8aVar.f())) {
                    e8aVar.l(-e8aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
