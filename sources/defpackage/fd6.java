package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class fd6 extends hua {
    public final hd6 R0;
    public final Paint S0;
    public ld6 T0;

    public fd6(Context context) {
        super(context);
        this.R0 = new hd6(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return ro2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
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
        hd6 hd6Var = this.R0;
        if (hd6Var != null) {
            if (motionEvent.getAction() == 0) {
                ld6 ld6Var = new ld6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                ld6Var.d(getLinkColor());
                this.T0 = ld6Var;
                hd6Var.a(ld6Var, null);
                ad6 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                nm.i3(new j66(this, ld6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                hd6Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                hd6Var.e(true);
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
