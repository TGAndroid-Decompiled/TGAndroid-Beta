package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class cpb extends eg9 {
    public boolean g3;
    public boolean h3;
    public final fpb i3;

    public cpb(fpb fpbVar, Context context) {
        super(context, null);
        this.i3 = fpbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        fpb fpbVar = this.i3;
        cpb cpbVar = fpbVar.e;
        previewDelegate = fpbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, cpbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void p0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        lib libVar = this.i3.d;
        if (libVar != null) {
            libVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}
