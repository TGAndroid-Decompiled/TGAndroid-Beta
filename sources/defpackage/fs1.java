package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fs1 extends fm1 {
    public final cw1 z2;

    public fs1(cw1 cw1Var, stb stbVar, Context context) {
        super(stbVar, context, false);
        this.z2 = cw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        cw1 cw1Var = this.z2;
        if (cw1Var.T8 == null) {
            float y = ((cw1Var.A0.getY() + cw1Var.R9) - getY()) - pl.M(4.0f);
            aVar = ((e) cw1Var).actionBar;
            if (aVar.getVisibility() == 0 || cw1Var.Ca != null) {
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
            cw1 cw1Var = this.z2;
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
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
            cw1 cw1Var = this.z2;
            aVar = ((e) cw1Var).actionBar;
            if (!aVar.B() && !cw1Var.b8()) {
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
