package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class dc6 extends qua {
    public final fc6 O0;
    public final Paint P0;
    public jc6 Q0;

    public dc6(Context context) {
        super(context);
        this.O0 = new fc6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return vo2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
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
        fc6 fc6Var = this.O0;
        if (fc6Var != null) {
            if (motionEvent.getAction() == 0) {
                jc6 jc6Var = new jc6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                jc6Var.d(getLinkColor());
                this.Q0 = jc6Var;
                fc6Var.a(jc6Var, null);
                yb6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                bm.g3(new g76(this, jc6Var, (byte) 7), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                fc6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                fc6Var.e(true);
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
