package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class skb extends lc9 {
    public boolean f3;
    public boolean g3;
    public final vkb h3;

    public skb(vkb vkbVar, Context context) {
        super(context, null);
        this.h3 = vkbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        aeb aebVar = this.h3.d;
        if (aebVar != null) {
            aebVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        my2 previewDelegate;
        oy2 e = oy2.e();
        vkb vkbVar = this.h3;
        skb skbVar = vkbVar.e;
        previewDelegate = vkbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, skbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}
