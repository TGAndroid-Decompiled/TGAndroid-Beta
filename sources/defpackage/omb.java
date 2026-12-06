package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class omb extends ce9 {
    public boolean g3;
    public boolean h3;
    public final rmb i3;

    public omb(rmb rmbVar, Context context) {
        super(context, null);
        this.i3 = rmbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        zfb zfbVar = this.i3.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ry2 previewDelegate;
        ty2 e = ty2.e();
        rmb rmbVar = this.i3;
        omb ombVar = rmbVar.e;
        previewDelegate = rmbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, ombVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
