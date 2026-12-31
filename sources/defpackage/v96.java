package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
public abstract class v96 extends kpa {
    public final x96 R0;
    public final Paint S0;
    public ba6 T0;

    public v96(Context context) {
        super(context);
        this.R0 = new x96(this);
        this.S0 = new Paint(1);
    }

    private int getLinkColor() {
        return en2.p(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.S0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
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
        x96 x96Var = this.R0;
        if (x96Var != null) {
            if (motionEvent.getAction() == 0) {
                ba6 ba6Var = new ba6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                ba6Var.d(getLinkColor());
                this.T0 = ba6Var;
                x96Var.a(ba6Var, null);
                q96 b = this.T0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                pm.i3(new b36(this, ba6Var, (byte) 16), ViewConfiguration.getLongPressTimeout());
                return true;
            } else if (motionEvent.getAction() == 1) {
                x96Var.e(true);
                if (this.T0 != null) {
                    performClick();
                }
                this.T0 = null;
                return true;
            } else if (motionEvent.getAction() == 3) {
                x96Var.e(true);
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
