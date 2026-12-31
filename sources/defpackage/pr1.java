package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pr1 extends wl1 {
    public final wu1 B0;

    public pr1(wu1 wu1Var, wue wueVar, Context context) {
        super(wueVar, context, false);
        this.B0 = wu1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        wu1 wu1Var = this.B0;
        if (wu1Var.a9 == null) {
            float y = ((wu1Var.E0.getY() + wu1Var.Y9) - getY()) - pm.M(4.0f);
            aVar = ((e) wu1Var).actionBar;
            if (aVar.getVisibility() == 0 || wu1Var.Ma != null) {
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
            wu1 wu1Var = this.B0;
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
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
            wu1 wu1Var = this.B0;
            aVar = ((e) wu1Var).actionBar;
            if (!aVar.D() && !wu1Var.m8()) {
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
