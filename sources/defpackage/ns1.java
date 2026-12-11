package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ns1 extends mm1 {
    public final hw1 y2;

    public ns1(hw1 hw1Var, ewb ewbVar, Context context) {
        super(ewbVar, context, false);
        this.y2 = hw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        hw1 hw1Var = this.y2;
        if (hw1Var.T8 == null) {
            float y = ((hw1Var.A0.getY() + hw1Var.R9) - getY()) - am.M(4.0f);
            aVar = ((e) hw1Var).actionBar;
            if (aVar.getVisibility() == 0 || hw1Var.Ga != null) {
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
            hw1 hw1Var = this.y2;
            aVar = ((e) hw1Var).actionBar;
            if (!aVar.C() && !hw1Var.c8()) {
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
            hw1 hw1Var = this.y2;
            aVar = ((e) hw1Var).actionBar;
            if (!aVar.C() && !hw1Var.c8()) {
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
