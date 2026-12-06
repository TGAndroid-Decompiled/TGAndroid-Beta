package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ks1 extends km1 {
    public final gw1 y2;

    public ks1(gw1 gw1Var, nvb nvbVar, Context context) {
        super(nvbVar, context, false);
        this.y2 = gw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        gw1 gw1Var = this.y2;
        if (gw1Var.T8 == null) {
            float y = ((gw1Var.A0.getY() + gw1Var.R9) - getY()) - ul.M(4.0f);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.getVisibility() == 0 || gw1Var.Ca != null) {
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
            gw1 gw1Var = this.y2;
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.b8()) {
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
            gw1 gw1Var = this.y2;
            aVar = ((e) gw1Var).actionBar;
            if (!aVar.C() && !gw1Var.b8()) {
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
