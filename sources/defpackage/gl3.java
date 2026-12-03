package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gl3 extends aj4 {
    public final sl3 I0;

    public gl3(sl3 sl3Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.I0 = sl3Var;
    }

    @Override
    public final void g() {
        sl3 sl3Var = this.I0;
        if (!sl3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            u31 J = c41.b0(sl3Var).J(2131624018, pl.U2(qf6.a0(null, null, 2131748687, qf6.M0(2131750764, null))), qf6.M0(2131746749, null), 5000, false, new cf3(this, (byte) 9));
            J.k(true);
            sl3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
