package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nm3 extends bl4 {
    public final zm3 L0;

    public nm3(zm3 zm3Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.L0 = zm3Var;
    }

    @Override
    public final void g() {
        zm3 zm3Var = this.L0;
        if (!zm3Var.getMessagesController().T3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            n41 J = u41.b0(zm3Var).J(2131624018, nm.X2(ki6.a0(null, null, 2131748583, ki6.M0(2131750730, null))), ki6.M0(2131746599, null), 5000, false, new ed3(this, (byte) 13));
            J.k(true);
            zm3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
