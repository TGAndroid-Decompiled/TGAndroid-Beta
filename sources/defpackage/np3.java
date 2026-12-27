package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class np3 extends so4 {
    public final zp3 L0;

    public np3(zp3 zp3Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.L0 = zp3Var;
    }

    @Override
    public final void g() {
        zp3 zp3Var = this.L0;
        if (!zp3Var.getMessagesController().T3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            q51 J = x51.b0(zp3Var).J(2131624018, an.X2(qo6.a0(null, null, 2131748583, qo6.M0(2131750730, null))), qo6.M0(2131746599, null), 5000, false, new bg3(this, (byte) 13));
            J.k(true);
            zp3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
