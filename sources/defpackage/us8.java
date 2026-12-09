package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class us8 extends wqc {
    public final ys8 A0;
    public long x0;
    public boolean y0;
    public final ts8 z0;

    public us8(ys8 ys8Var, Context context) {
        super(context);
        this.A0 = ys8Var;
        try {
            Field declaredField = wqc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            ts8 ts8Var = new ts8(this, getContext());
            this.z0 = ts8Var;
            declaredField.set(this, ts8Var);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        ts8 ts8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (ts8Var = this.z0) != null && ts8Var.isFinished()) {
                this.y0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                ys8 ys8Var = this.A0;
                int i2 = ys8Var.w1;
                if (i > 0) {
                    if (i2 + 1 < ys8Var.j1.size()) {
                        x(ys8Var.w1 + 1, true);
                    }
                } else {
                    int i3 = i2 - 1;
                    if (i3 >= 0) {
                        x(i3, true);
                    }
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M = bm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.A0.r1) {
            boolean A = A(motionEvent);
            if (!super.onTouchEvent(motionEvent) && !A) {
                return false;
            }
            return true;
        }
        return false;
    }
}
