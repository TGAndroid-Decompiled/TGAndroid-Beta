package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class mk3 extends fi4 {
    public final yk3 I0;

    public mk3(yk3 yk3Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.I0 = yk3Var;
    }

    @Override
    public final void g() {
        yk3 yk3Var = this.I0;
        if (!yk3Var.getMessagesController().M3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            h31 J = p31.b0(yk3Var).J(2131624018, gl.T2(ue6.a0(null, null, 2131748687, ue6.M0(2131750764, null))), ue6.M0(2131746749, null), 5000, false, new ie3(this, (byte) 9));
            J.k(true);
            yk3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
