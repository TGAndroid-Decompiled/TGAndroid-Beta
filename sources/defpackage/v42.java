package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class v42 extends dg9 {
    public final byte g3;
    public final Paint h3;
    public final h52 i3;

    public v42(h52 h52Var, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.g3 = b;
        switch (b) {
            case 1:
                this.i3 = h52Var;
                super(context, yxbVar);
                this.h3 = new Paint();
                return;
            default:
                this.i3 = h52Var;
                this.h3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        Paint paint = this.h3;
        float f = 2.1474836E9f;
        h52 h52Var = this.i3;
        switch (b) {
            case 0:
                if (h52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(cyb.v0(null, cyb.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (h52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(cyb.v0(null, cyb.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (this.i3.J != 0) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
