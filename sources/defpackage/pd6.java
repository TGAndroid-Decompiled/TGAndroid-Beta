package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class pd6 extends xxa {
    public final rd6 O0;
    public final Paint P0;
    public vd6 Q0;

    public pd6(Context context) {
        super(context);
        this.O0 = new rd6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return fp2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.P0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.O0.g(canvas)) {
            invalidate();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        rd6 rd6Var = this.O0;
        if (rd6Var != null) {
            if (motionEvent.getAction() == 0) {
                vd6 vd6Var = new vd6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                vd6Var.d(getLinkColor());
                this.Q0 = vd6Var;
                rd6Var.a(vd6Var, null);
                kd6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                bm.h3(new n86(this, vd6Var, (byte) 8), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                rd6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                rd6Var.e(true);
                this.Q0 = null;
                return true;
            }
        }
        if (this.Q0 == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
