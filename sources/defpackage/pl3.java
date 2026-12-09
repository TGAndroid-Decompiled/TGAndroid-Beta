package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class pl3 extends rj4 {
    public final bm3 I0;

    public pl3(bm3 bm3Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.I0 = bm3Var;
    }

    @Override
    public final void g() {
        bm3 bm3Var = this.I0;
        if (!bm3Var.getMessagesController().N3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e41 J = m41.b0(bm3Var).J(2131624018, bm.V2(kh6.a0(null, null, 2131748679, kh6.M0(2131750765, null))), kh6.M0(2131746701, null), 5000, false, new ed3(this, (byte) 11));
            J.k(true);
            bm3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
