package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class rob extends ag9 {
    public boolean g3;
    public boolean h3;
    public final uob i3;

    public rob(uob uobVar, Context context) {
        super(context, null);
        this.i3 = uobVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        uob uobVar = this.i3;
        rob robVar = uobVar.e;
        previewDelegate = uobVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, robVar, previewDelegate, this.o2);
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
        bib bibVar = this.i3.d;
        if (bibVar != null) {
            bibVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}
