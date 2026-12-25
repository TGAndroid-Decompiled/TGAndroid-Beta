package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class au1 extends do1 {
    public final wx1 B0;

    public au1(wx1 wx1Var, z6c z6cVar, Context context) {
        super(z6cVar, context, false);
        this.B0 = wx1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        wx1 wx1Var = this.B0;
        if (wx1Var.Z8 == null) {
            float y = ((wx1Var.E0.getY() + wx1Var.X9) - getY()) - cn.M(4.0f);
            aVar = ((e) wx1Var).actionBar;
            if (aVar.getVisibility() == 0 || wx1Var.La != null) {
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
            wx1 wx1Var = this.B0;
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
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
            wx1 wx1Var = this.B0;
            aVar = ((e) wx1Var).actionBar;
            if (!aVar.E() && !wx1Var.j8()) {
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
