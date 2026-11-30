package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gr1 extends fl1 {
    public final cv1 z2;

    public gr1(cv1 cv1Var, trb trbVar, Context context) {
        super(trbVar, context, false);
        this.z2 = cv1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        cv1 cv1Var = this.z2;
        if (cv1Var.T8 == null) {
            float y = ((cv1Var.A0.getY() + cv1Var.R9) - getY()) - hl.M(4.0f);
            aVar = ((e) cv1Var).actionBar;
            if (aVar.getVisibility() == 0 || cv1Var.Ca != null) {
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
            cv1 cv1Var = this.z2;
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.y() && !cv1Var.a8()) {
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
            cv1 cv1Var = this.z2;
            aVar = ((e) cv1Var).actionBar;
            if (!aVar.y() && !cv1Var.a8()) {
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
