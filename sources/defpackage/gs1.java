package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gs1 extends im1 {
    public final zv1 y0;

    public gs1(zv1 zv1Var, k0c k0cVar, Context context) {
        super(k0cVar, context, false);
        this.y0 = zv1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        zv1 zv1Var = this.y0;
        if (zv1Var.V8 == null) {
            float y = ((zv1Var.B0.getY() + zv1Var.T9) - getY()) - bm.M(4.0f);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.getVisibility() == 0 || zv1Var.Ha != null) {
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
            zv1 zv1Var = this.y0;
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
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
            zv1 zv1Var = this.y0;
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.C() && !zv1Var.a8()) {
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
