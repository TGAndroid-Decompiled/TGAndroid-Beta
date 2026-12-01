package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class akb extends ub9 {
    public boolean f3;
    public boolean g3;
    public final dkb h3;

    public akb(dkb dkbVar, Context context) {
        super(context, null);
        this.h3 = dkbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        idb idbVar = this.h3.d;
        if (idbVar != null) {
            idbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tx2 previewDelegate;
        vx2 e = vx2.e();
        dkb dkbVar = this.h3;
        akb akbVar = dkbVar.e;
        previewDelegate = dkbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, akbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
