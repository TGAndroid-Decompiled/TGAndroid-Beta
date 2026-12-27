package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vt1 extends zn1 {
    public final rx1 B0;

    public vt1(rx1 rx1Var, krd krdVar, Context context) {
        super(krdVar, context, false);
        this.B0 = rx1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        rx1 rx1Var = this.B0;
        if (rx1Var.a9 == null) {
            float y = ((rx1Var.E0.getY() + rx1Var.Y9) - getY()) - an.M(4.0f);
            aVar = ((e) rx1Var).actionBar;
            if (aVar.getVisibility() == 0 || rx1Var.Ma != null) {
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
            rx1 rx1Var = this.B0;
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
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
            rx1 rx1Var = this.B0;
            aVar = ((e) rx1Var).actionBar;
            if (!aVar.D() && !rx1Var.m8()) {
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
