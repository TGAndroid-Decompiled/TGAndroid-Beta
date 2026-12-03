package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class tkb extends mc9 {
    public boolean f3;
    public boolean g3;
    public final wkb h3;

    public tkb(wkb wkbVar, Context context) {
        super(context, null);
        this.h3 = wkbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        beb bebVar = this.h3.d;
        if (bebVar != null) {
            bebVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ny2 previewDelegate;
        py2 e = py2.e();
        wkb wkbVar = this.h3;
        tkb tkbVar = wkbVar.e;
        previewDelegate = wkbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, tkbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
