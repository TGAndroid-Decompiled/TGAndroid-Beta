package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class cu1 extends fo1 {
    public final yx1 B0;

    public cu1(yx1 yx1Var, h8c h8cVar, Context context) {
        super(h8cVar, context, false);
        this.B0 = yx1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        yx1 yx1Var = this.B0;
        if (yx1Var.Z8 == null) {
            float y = ((yx1Var.E0.getY() + yx1Var.X9) - getY()) - cn.M(4.0f);
            aVar = ((e) yx1Var).actionBar;
            if (aVar.getVisibility() == 0 || yx1Var.La != null) {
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
            yx1 yx1Var = this.B0;
            aVar = ((e) yx1Var).actionBar;
            if (!aVar.D() && !yx1Var.i8()) {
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
            yx1 yx1Var = this.B0;
            aVar = ((e) yx1Var).actionBar;
            if (!aVar.D() && !yx1Var.i8()) {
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
