package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cm3 extends gk4 {
    public final om3 I0;

    public cm3(om3 om3Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.I0 = om3Var;
    }

    @Override
    public final void g() {
        om3 om3Var = this.I0;
        if (!om3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e41 J = m41.b0(om3Var).J(2131624018, bm.V2(ii6.a0(null, null, 2131748662, ii6.M0(2131750766, null))), ii6.M0(2131746677, null), 5000, false, new xf3(this, (byte) 9));
            J.k(true);
            om3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
