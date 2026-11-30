package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class uib extends ra9 {
    public boolean f3;
    public boolean g3;
    public final xib h3;

    public uib(xib xibVar, Context context) {
        super(context, null);
        this.h3 = xibVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        ecb ecbVar = this.h3.d;
        if (ecbVar != null) {
            ecbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ax2 previewDelegate;
        cx2 e = cx2.e();
        xib xibVar = this.h3;
        uib uibVar = xibVar.e;
        previewDelegate = xibVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, uibVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
