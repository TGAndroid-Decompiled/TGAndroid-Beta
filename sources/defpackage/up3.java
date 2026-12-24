package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class up3 extends bp4 {
    public final gq3 L0;

    public up3(gq3 gq3Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.L0 = gq3Var;
    }

    @Override
    public final void g() {
        gq3 gq3Var = this.L0;
        if (!gq3Var.getMessagesController().R3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            w51 J = d61.b0(gq3Var).J(2131624018, cn.W2(xo6.a0(null, null, 2131748580, xo6.M0(2131750730, null))), xo6.M0(2131746596, null), 5000, false, new kg3(this, (byte) 12));
            J.k(true);
            gq3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
