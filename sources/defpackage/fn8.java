package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class fn8 extends hlc {
    public final jn8 A0;
    public long x0;
    public boolean y0;
    public final en8 z0;

    public fn8(jn8 jn8Var, Context context) {
        super(context);
        this.A0 = jn8Var;
        try {
            Field declaredField = hlc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            en8 en8Var = new en8(this, getContext());
            this.z0 = en8Var;
            declaredField.set(this, en8Var);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        en8 en8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (en8Var = this.z0) != null && en8Var.isFinished()) {
                this.y0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                jn8 jn8Var = this.A0;
                int i2 = jn8Var.A1;
                if (i > 0) {
                    if (i2 + 1 < jn8Var.n1.size()) {
                        x(jn8Var.A1 + 1, true);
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
        int L = hm.L(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            L = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(L + this.A0.F1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.A0.v1) {
            boolean A = A(motionEvent);
            if (!super.onTouchEvent(motionEvent) && !A) {
                return false;
            }
            return true;
        }
        return false;
    }
}
