package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nhb extends l99 {
    public boolean f3;
    public boolean g3;
    public final qhb h3;

    public nhb(qhb qhbVar, Context context) {
        super(context, null);
        this.h3 = qhbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        wab wabVar = this.h3.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yw2 previewDelegate;
        ax2 e = ax2.e();
        qhb qhbVar = this.h3;
        nhb nhbVar = qhbVar.e;
        previewDelegate = qhbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, nhbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
