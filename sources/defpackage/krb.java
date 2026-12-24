package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class krb extends bi9 {
    public boolean f3;
    public boolean g3;
    public final nrb h3;

    public krb(nrb nrbVar, Context context) {
        super(context, null);
        this.h3 = nrbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        dz2 previewDelegate;
        fz2 e = fz2.e();
        nrb nrbVar = this.h3;
        krb krbVar = nrbVar.e;
        previewDelegate = nrbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, krbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void q0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        lnb lnbVar = this.h3.d;
        if (lnbVar != null) {
            lnbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }
}
