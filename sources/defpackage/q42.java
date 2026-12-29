package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class q42 extends ch9 {
    public final byte i3;
    public final Paint j3;
    public final c52 k3;

    public q42(c52 c52Var, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = c52Var;
                super(context, uleVar);
                this.j3 = new Paint();
                return;
            default:
                this.k3 = c52Var;
                this.j3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        c52 c52Var = this.k3;
        switch (b) {
            case 0:
                if (c52Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(yle.v0(null, yle.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (c52Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(yle.v0(null, yle.b5, false));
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
