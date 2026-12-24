package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fzb extends uo9 {
    public boolean i3;
    public boolean j3;
    public final izb k3;

    public fzb(izb izbVar, Context context) {
        super(context, null);
        this.k3 = izbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n13 previewDelegate;
        p13 e = p13.e();
        izb izbVar = this.k3;
        fzb fzbVar = izbVar.e;
        previewDelegate = izbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, fzbVar, previewDelegate, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.i3 == canScrollHorizontally && this.j3 == canScrollHorizontally2) {
            return;
        }
        gsb gsbVar = this.k3.d;
        if (gsbVar != null) {
            gsbVar.invalidate();
        }
        this.i3 = canScrollHorizontally;
        this.j3 = canScrollHorizontally2;
    }
}
