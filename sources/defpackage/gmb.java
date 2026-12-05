package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gmb extends td9 {
    public boolean f3;
    public boolean g3;
    public final jmb h3;

    public gmb(jmb jmbVar, Context context) {
        super(context, null);
        this.h3 = jmbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        qfb qfbVar = this.h3.d;
        if (qfbVar != null) {
            qfbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        my2 previewDelegate;
        oy2 e = oy2.e();
        jmb jmbVar = this.h3;
        gmb gmbVar = jmbVar.e;
        previewDelegate = jmbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, gmbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
