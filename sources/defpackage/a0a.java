package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class a0a implements Runnable {
    public final byte a;
    public final b0a b;

    public a0a(b0a b0aVar, byte b) {
        this.a = b;
        this.b = b0aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.requestLayout();
                return;
            default:
                c0a c0aVar = b0aVar.P;
                OverScroller overScroller = b0aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -b0aVar.f();
                    float f4 = currY;
                    b0aVar.k(f4);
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
                        b0aVar.l(f2, f, 380.0f);
                        return;
                    }
                    b0aVar.postOnAnimation(b0aVar.s);
                    return;
                }
                if (c0aVar.e0 + c0aVar.i0 < a.getCurrentActionBarHeight() + c0aVar.R.b && c0aVar.i0 > (-b0aVar.f())) {
                    b0aVar.l(-b0aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
