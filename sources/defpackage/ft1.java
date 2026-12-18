package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ft1 extends hn1 {
    public final zw1 B0;

    public ft1(zw1 zw1Var, f6c f6cVar, Context context) {
        super(f6cVar, context, false);
        this.B0 = zw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        zw1 zw1Var = this.B0;
        if (zw1Var.X8 == null) {
            float y = ((zw1Var.D0.getY() + zw1Var.V9) - getY()) - cm.M(4.0f);
            aVar = ((e) zw1Var).actionBar;
            if (aVar.getVisibility() == 0 || zw1Var.Ja != null) {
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
            zw1 zw1Var = this.B0;
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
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
            zw1 zw1Var = this.B0;
            aVar = ((e) zw1Var).actionBar;
            if (!aVar.B() && !zw1Var.f8()) {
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
