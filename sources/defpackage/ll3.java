package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ll3 extends nj4 {
    public final xl3 I0;

    public ll3(xl3 xl3Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.I0 = xl3Var;
    }

    @Override
    public final void g() {
        xl3 xl3Var = this.I0;
        if (!xl3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            z31 J = h41.b0(xl3Var).J(2131624018, ul.U2(fg6.a0(null, null, 2131748688, fg6.M0(2131750765, null))), fg6.M0(2131746710, null), 5000, false, new hf3(this, (byte) 9));
            J.k(true);
            xl3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
