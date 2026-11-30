package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class rj3 extends ch4 {
    public final dk3 I0;

    public rj3(dk3 dk3Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.I0 = dk3Var;
    }

    @Override
    public final void g() {
        dk3 dk3Var = this.I0;
        if (!dk3Var.getMessagesController().M3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            w21 J = e31.b0(dk3Var).J(2131624018, gl.T2(sc6.a0(null, null, 2131748690, sc6.M0(2131750764, null))), sc6.M0(2131746754, null), 5000, false, new ih3(this, (byte) 7));
            J.k(true);
            dk3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
