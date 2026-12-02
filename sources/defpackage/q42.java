package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class q42 extends mc9 {
    public final byte f3;
    public final Paint g3;
    public final c52 h3;

    public q42(c52 c52Var, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = c52Var;
                super(context, stbVar);
                this.g3 = new Paint();
                return;
            default:
                this.h3 = c52Var;
                this.g3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        Paint paint = this.g3;
        float f = 2.1474836E9f;
        c52 c52Var = this.h3;
        switch (b) {
            case 0:
                if (c52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(xtb.w0(null, xtb.h5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (c52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(xtb.w0(null, xtb.h5, false));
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
