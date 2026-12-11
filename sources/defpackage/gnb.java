package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gnb extends ye9 {
    public boolean g3;
    public boolean h3;
    public final jnb i3;

    public gnb(jnb jnbVar, Context context) {
        super(context, null);
        this.i3 = jnbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        pgb pgbVar = this.i3.d;
        if (pgbVar != null) {
            pgbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ty2 previewDelegate;
        vy2 e = vy2.e();
        jnb jnbVar = this.i3;
        gnb gnbVar = jnbVar.e;
        previewDelegate = jnbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, gnbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
