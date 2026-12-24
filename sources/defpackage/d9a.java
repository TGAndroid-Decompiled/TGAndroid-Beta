package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class d9a implements Runnable {
    public final byte a;
    public final e9a b;

    public d9a(e9a e9aVar, byte b) {
        this.a = b;
        this.b = e9aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        e9a e9aVar = this.b;
        switch (b) {
            case 0:
                e9aVar.requestLayout();
                return;
            default:
                f9a f9aVar = e9aVar.S;
                OverScroller overScroller = e9aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -e9aVar.f();
                    float f4 = currY;
                    e9aVar.k(f4);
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
                        e9aVar.l(f2, f, 380.0f);
                        return;
                    }
                    e9aVar.postOnAnimation(e9aVar.s);
                    return;
                }
                if (f9aVar.h0 + f9aVar.l0 < a.getCurrentActionBarHeight() + f9aVar.U.b && f9aVar.l0 > (-e9aVar.f())) {
                    e9aVar.l(-e9aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
