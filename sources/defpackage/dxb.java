package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class dxb extends bn9 {
    public boolean j3;
    public boolean k3;
    public final gxb l3;

    public dxb(gxb gxbVar, Context context) {
        super(context, null);
        this.l3 = gxbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l03 previewDelegate;
        n03 e = n03.e();
        gxb gxbVar = this.l3;
        dxb dxbVar = gxbVar.e;
        previewDelegate = gxbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, dxbVar, previewDelegate, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.j3 == canScrollHorizontally && this.k3 == canScrollHorizontally2) {
            return;
        }
        ylb ylbVar = this.l3.d;
        if (ylbVar != null) {
            ylbVar.invalidate();
        }
        this.j3 = canScrollHorizontally;
        this.k3 = canScrollHorizontally2;
    }
}
