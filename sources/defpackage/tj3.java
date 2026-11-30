package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tj3 extends ih4 {
    public final gk3 I0;

    public tj3(gk3 gk3Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.I0 = gk3Var;
    }

    @Override
    public final void g() {
        gk3 gk3Var = this.I0;
        if (!gk3Var.getMessagesController().M3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            w21 J = e31.b0(gk3Var).J(2131624018, hl.T2(xd6.a0(null, null, 2131748690, xd6.M0(2131750764, null))), xd6.M0(2131746754, null), 5000, false, new lh3(this, (byte) 7));
            J.k(true);
            gk3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
