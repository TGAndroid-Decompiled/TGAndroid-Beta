package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class ej8 extends k9c {
    public final byte N = 1;

    public ej8(Context context, aw5 aw5Var, int i) {
        super(context, aw5Var, i);
    }

    public final void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.N) {
            case 0:
                if (canvas.isHardwareAccelerated()) {
                    super.draw(canvas);
                    return;
                } else {
                    t2d.a(canvas, this, new hi7(this, (byte) 11));
                    return;
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.N) {
            case 1:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public ej8(Context context, aw5 aw5Var, int i, long j, f6c f6cVar) {
        super(context, aw5Var, i, j, f6cVar);
    }
}
