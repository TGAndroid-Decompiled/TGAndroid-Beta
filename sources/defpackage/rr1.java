package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rr1 extends rl1 {
    public final ov1 z2;

    public rr1(ov1 ov1Var, atb atbVar, Context context) {
        super(atbVar, context, false);
        this.z2 = ov1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        ov1 ov1Var = this.z2;
        if (ov1Var.T8 == null) {
            float y = ((ov1Var.A0.getY() + ov1Var.R9) - getY()) - gl.M(4.0f);
            aVar = ((e) ov1Var).actionBar;
            if (aVar.getVisibility() == 0 || ov1Var.Ca != null) {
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
            ov1 ov1Var = this.z2;
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.b8()) {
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
            ov1 ov1Var = this.z2;
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.b8()) {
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
