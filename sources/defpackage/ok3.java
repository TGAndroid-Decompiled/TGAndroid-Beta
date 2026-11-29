package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ok3 extends kh4 {
    public final bl3 I0;

    public ok3(bl3 bl3Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.I0 = bl3Var;
    }

    @Override
    public final void g() {
        bl3 bl3Var = this.I0;
        if (!bl3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            v31 J = d41.b0(bl3Var).J(2131624018, hm.S2(nd6.a0(null, null, 2131748666, nd6.M0(2131750740, null))), nd6.M0(2131746730, null), 5000, false, new ke3(this, (byte) 9));
            J.k(true);
            bl3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
