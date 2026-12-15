package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class d0a implements Runnable {
    public final byte a;
    public final e0a b;

    public d0a(e0a e0aVar, byte b) {
        this.a = b;
        this.b = e0aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        e0a e0aVar = this.b;
        switch (b) {
            case 0:
                e0aVar.requestLayout();
                return;
            default:
                f0a f0aVar = e0aVar.P;
                OverScroller overScroller = e0aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -e0aVar.f();
                    float f4 = currY;
                    e0aVar.k(f4);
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
                        e0aVar.l(f2, f, 380.0f);
                        return;
                    }
                    e0aVar.postOnAnimation(e0aVar.s);
                    return;
                }
                if (f0aVar.e0 + f0aVar.i0 < a.getCurrentActionBarHeight() + f0aVar.R.b && f0aVar.i0 > (-e0aVar.f())) {
                    e0aVar.l(-e0aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
