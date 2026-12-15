package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ns1 extends lm1 {
    public final gw1 y0;

    public ns1(gw1 gw1Var, yxb yxbVar, Context context) {
        super(yxbVar, context, false);
        this.y0 = gw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        gw1 gw1Var = this.y0;
        if (gw1Var.T8 == null) {
            float y = ((gw1Var.A0.getY() + gw1Var.R9) - getY()) - bm.M(4.0f);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.getVisibility() == 0 || gw1Var.Fa != null) {
                y -= a.getCurrentActionBarHeight() / 2.0f;
            }
            if (y > 0.0f) {
                if (y < getMeasuredHeight()) {
                    canvas.save();
                    canvas.clipRect(0.0f, y, getMeasuredWidth(), getMeasuredHeight());
                    super.onDraw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            gw1 gw1Var = this.y0;
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() != 0.0f) {
            gw1 gw1Var = this.y0;
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.Y7()) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void setAlpha(float f) {
        int i;
        super.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
