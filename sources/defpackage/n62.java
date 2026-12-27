package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
public final class n62 extends oo9 {
    public final byte i3;
    public final Paint j3;
    public final z62 k3;

    public n62(z62 z62Var, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = z62Var;
                super(context, krdVar);
                this.j3 = new Paint();
                return;
            default:
                this.k3 = z62Var;
                this.j3 = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        z62 z62Var = this.k3;
        switch (b) {
            case 0:
                if (z62Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(ord.v0(null, ord.b5, false));
                }
                super.dispatchDraw(canvas);
                return;
            default:
                if (z62Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(ord.v0(null, ord.b5, false));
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
