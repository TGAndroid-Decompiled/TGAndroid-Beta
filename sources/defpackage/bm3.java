package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bm3 extends dk4 {
    public final nm3 I0;

    public bm3(nm3 nm3Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.I0 = nm3Var;
    }

    @Override
    public final void g() {
        nm3 nm3Var = this.I0;
        if (!nm3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e41 J = m41.b0(nm3Var).J(2131624018, bm.V2(fi6.a0(null, null, 2131748662, fi6.M0(2131750766, null))), fi6.M0(2131746677, null), 5000, false, new xf3(this, (byte) 9));
            J.k(true);
            nm3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
