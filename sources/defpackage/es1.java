package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class es1 extends dm1 {
    public final zv1 z2;

    public es1(zv1 zv1Var, wqb wqbVar, Context context) {
        super(wqbVar, context, false);
        this.z2 = zv1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        zv1 zv1Var = this.z2;
        if (zv1Var.S8 == null) {
            float y = ((zv1Var.A0.getY() + zv1Var.Q9) - getY()) - hm.L(4.0f);
            aVar = ((e) zv1Var).actionBar;
            if (aVar.getVisibility() == 0 || zv1Var.Ba != null) {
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
            zv1 zv1Var = this.z2;
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.z() && !zv1Var.c8()) {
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
            zv1 zv1Var = this.z2;
            aVar = ((e) zv1Var).actionBar;
            if (!aVar.z() && !zv1Var.c8()) {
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
