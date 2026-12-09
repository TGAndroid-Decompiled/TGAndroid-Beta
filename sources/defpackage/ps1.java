package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ps1 extends pm1 {
    public final kw1 y2;

    public ps1(kw1 kw1Var, iwb iwbVar, Context context) {
        super(iwbVar, context, false);
        this.y2 = kw1Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        kw1 kw1Var = this.y2;
        if (kw1Var.T8 == null) {
            float y = ((kw1Var.A0.getY() + kw1Var.R9) - getY()) - bm.M(4.0f);
            aVar = ((e) kw1Var).actionBar;
            if (aVar.getVisibility() == 0 || kw1Var.Ca != null) {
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
            kw1 kw1Var = this.y2;
            aVar = ((e) kw1Var).actionBar;
            if (!aVar.C() && !kw1Var.b8()) {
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
            kw1 kw1Var = this.y2;
            aVar = ((e) kw1Var).actionBar;
            if (!aVar.C() && !kw1Var.b8()) {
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
