package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class u62 extends uo9 {
    public final byte i3;
    public final Paint j3;
    public final g72 k3;

    public u62(g72 g72Var, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = g72Var;
                super(context, h8cVar);
                this.j3 = new Paint();
                return;
            default:
                this.k3 = g72Var;
                this.j3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        g72 g72Var = this.k3;
        switch (b) {
            case 0:
                if (g72Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(l8c.v0(null, l8c.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (g72Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(l8c.v0(null, l8c.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (this.k3.M != 0) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
