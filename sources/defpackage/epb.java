package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class epb extends gg9 {
    public boolean g3;
    public boolean h3;
    public final hpb i3;

    public epb(hpb hpbVar, Context context) {
        super(context, null);
        this.i3 = hpbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        hpb hpbVar = this.i3;
        epb epbVar = hpbVar.e;
        previewDelegate = hpbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, epbVar, previewDelegate, this.o2);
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
        nib nibVar = this.i3.d;
        if (nibVar != null) {
            nibVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}
