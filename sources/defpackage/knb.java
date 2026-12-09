package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class knb extends hf9 {
    public boolean g3;
    public boolean h3;
    public final nnb i3;

    public knb(nnb nnbVar, Context context) {
        super(context, null);
        this.i3 = nnbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        rcb rcbVar = this.i3.d;
        if (rcbVar != null) {
            rcbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wy2 previewDelegate;
        yy2 e = yy2.e();
        nnb nnbVar = this.i3;
        knb knbVar = nnbVar.e;
        previewDelegate = nnbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, knbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
