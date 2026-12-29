package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class om3 extends cl4 {
    public final an3 L0;

    public om3(an3 an3Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.L0 = an3Var;
    }

    @Override
    public final void g() {
        an3 an3Var = this.L0;
        if (!an3Var.getMessagesController().R3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            o41 J = v41.b0(an3Var).J(2131624018, nm.X2(fj6.a0(null, null, 2131748580, fj6.M0(2131750730, null))), fj6.M0(2131746566, null), 5000, false, new fd3(this, (byte) 13));
            J.k(true);
            an3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
