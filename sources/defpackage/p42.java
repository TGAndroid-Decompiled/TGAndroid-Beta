package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class p42 extends bi9 {
    public final byte f3;
    public final Paint g3;
    public final b52 h3;

    public p42(b52 b52Var, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = b52Var;
                super(context, k0cVar);
                this.g3 = new Paint();
                return;
            default:
                this.h3 = b52Var;
                this.g3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        Paint paint = this.g3;
        float f = 2.1474836E9f;
        b52 b52Var = this.h3;
        switch (b) {
            case 0:
                if (b52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(p0c.v0(null, p0c.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (b52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(p0c.v0(null, p0c.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (this.h3.J != 0) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
