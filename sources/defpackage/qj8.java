package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class qj8 extends dac {
    public final byte N = 1;

    public qj8(Context context, dx5 dx5Var, int i) {
        super(context, dx5Var, i);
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
                    s3d.a(canvas, this, new bi7(this, (byte) 12));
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

    public qj8(Context context, dx5 dx5Var, int i, long j, z6c z6cVar) {
        super(context, dx5Var, i, j, z6cVar);
    }
}
