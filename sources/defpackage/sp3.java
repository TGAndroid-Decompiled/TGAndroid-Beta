package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class sp3 extends ap4 {
    public final eq3 L0;

    public sp3(eq3 eq3Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.L0 = eq3Var;
    }

    @Override
    public final void g() {
        eq3 eq3Var = this.L0;
        if (!eq3Var.getMessagesController().S3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            u51 J = b61.b0(eq3Var).J(2131624018, cn.W2(uo6.a0(null, null, 2131748583, uo6.M0(2131750730, null))), uo6.M0(2131746599, null), 5000, false, new hg3(this, (byte) 13));
            J.k(true);
            eq3Var.t3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
