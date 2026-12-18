package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class po3 extends wn4 {
    public final bp3 L0;

    public po3(bp3 bp3Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.L0 = bp3Var;
    }

    @Override
    public final void g() {
        bp3 bp3Var = this.L0;
        if (!bp3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            w41 J = d51.b0(bp3Var).J(2131624018, cm.V2(on6.a0(null, null, 2131748626, on6.M0(2131750766, null))), on6.M0(2131746641, null), 5000, false, new pi3(this, (byte) 10));
            J.k(true);
            bp3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
