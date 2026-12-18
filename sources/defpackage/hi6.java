package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class hi6 extends t3b {
    public final ji6 R0;
    public final Paint S0;
    public ni6 T0;

    public hi6(Context context) {
        super(context);
        this.R0 = new ji6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return lq2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.R0.g(canvas)) {
            invalidate();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        ji6 ji6Var = this.R0;
        if (ji6Var != null) {
            if (motionEvent.getAction() == 0) {
                ni6 ni6Var = new ni6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                ni6Var.d(getLinkColor());
                this.T0 = ni6Var;
                ji6Var.a(ni6Var, null);
                ci6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                cm.g3(new xb6(this, ni6Var, (byte) 14), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                ji6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                ji6Var.e(true);
                this.T0 = null;
                return true;
            }
        }
        if (this.T0 == null && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
