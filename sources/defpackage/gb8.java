package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class gb8 extends czb {
    public final byte I = 1;

    public gb8(Context context, iq5 iq5Var, int i) {
        super(context, iq5Var, i);
    }

    public final void b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.I) {
            case 0:
                if (canvas.isHardwareAccelerated()) {
                    super.draw(canvas);
                    return;
                } else {
                    gqc.a(canvas, this, new vn7(this, (byte) 10));
                    return;
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.I) {
            case 1:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public gb8(Context context, iq5 iq5Var, int i, long j, ewb ewbVar) {
        super(context, iq5Var, i, j, ewbVar);
    }
}
