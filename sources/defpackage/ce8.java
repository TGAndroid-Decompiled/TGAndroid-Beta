package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class ce8 extends p3c {
    public final byte K = 1;

    public ce8(Context context, tr5 tr5Var, int i) {
        super(context, tr5Var, i);
    }

    public final void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.K) {
            case 0:
                if (canvas.isHardwareAccelerated()) {
                    super.draw(canvas);
                    return;
                } else {
                    svc.a(canvas, this, new qc7(this, (byte) 12));
                    return;
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 1:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public ce8(Context context, tr5 tr5Var, int i, long j, k0c k0cVar) {
        super(context, tr5Var, i, j, k0cVar);
    }
}
