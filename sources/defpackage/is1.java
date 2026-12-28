package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class is1 extends om1 {
    public final yv1 B0;

    public is1(yv1 yv1Var, wie wieVar, Context context) {
        super(wieVar, context, false);
        this.B0 = yv1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        yv1 yv1Var = this.B0;
        if (yv1Var.a9 == null) {
            float y = ((yv1Var.E0.getY() + yv1Var.Y9) - getY()) - nm.M(4.0f);
            aVar = ((e) yv1Var).actionBar;
            if (aVar.getVisibility() == 0 || yv1Var.Ma != null) {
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
            yv1 yv1Var = this.B0;
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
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
            yv1 yv1Var = this.B0;
            aVar = ((e) yv1Var).actionBar;
            if (!aVar.D() && !yv1Var.m8()) {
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
