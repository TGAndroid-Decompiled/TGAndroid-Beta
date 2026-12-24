package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class bm3 extends ck4 {
    public final om3 I0;

    public bm3(om3 om3Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.I0 = om3Var;
    }

    @Override
    public final void g() {
        om3 om3Var = this.I0;
        if (!om3Var.getMessagesController().P3()) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            b41 J = j41.b0(om3Var).J(2131624018, bm.W2(wi6.a0(null, null, 2131748613, wi6.M0(2131750763, null))), wi6.M0(2131746627, null), 5000, false, new uf3(this, (byte) 9));
            J.k(true);
            om3Var.q3 = J;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
