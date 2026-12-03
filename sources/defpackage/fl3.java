package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fl3 extends zi4 {
    public final rl3 I0;

    public fl3(rl3 rl3Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.I0 = rl3Var;
    }

    @Override
    public final void g() {
        rl3 rl3Var = this.I0;
        if (!rl3Var.getMessagesController().L3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            t31 J = b41.b0(rl3Var).J(2131624018, ol.T2(of6.a0(null, null, 2131748687, of6.M0(2131750764, null))), of6.M0(2131746749, null), 5000, false, new bf3(this, (byte) 9));
            J.k(true);
            rl3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
