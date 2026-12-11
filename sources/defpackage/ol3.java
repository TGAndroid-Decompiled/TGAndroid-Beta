package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ol3 extends rj4 {
    public final am3 I0;

    public ol3(am3 am3Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.I0 = am3Var;
    }

    @Override
    public final void g() {
        am3 am3Var = this.I0;
        if (!am3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e41 J = m41.b0(am3Var).J(2131624018, am.V2(jh6.a0(null, null, 2131748671, jh6.M0(2131750766, null))), jh6.M0(2131746693, null), 5000, false, new kf3(this, (byte) 9));
            J.k(true);
            am3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
