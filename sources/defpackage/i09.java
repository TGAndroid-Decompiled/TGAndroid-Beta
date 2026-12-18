package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class i09 extends z2d {
    public long A0;
    public boolean B0;
    public final h09 C0;
    public final m09 D0;

    public i09(m09 m09Var, Context context) {
        super(context);
        this.D0 = m09Var;
        try {
            Field declaredField = z2d.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            h09 h09Var = new h09(this, getContext());
            this.C0 = h09Var;
            declaredField.set(this, h09Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        h09 h09Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (h09Var = this.C0) != null && h09Var.isFinished()) {
                this.B0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                m09 m09Var = this.D0;
                int i2 = m09Var.z1;
                if (i > 0) {
                    if (i2 + 1 < m09Var.m1.size()) {
                        x(m09Var.z1 + 1, true);
                    }
                } else {
                    int i3 = i2 - 1;
                    if (i3 >= 0) {
                        x(i3, true);
                    }
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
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
        int M = cm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.D0.u1) {
            boolean A = A(motionEvent);
            if (!super.onTouchEvent(motionEvent) && !A) {
                return false;
            }
            return true;
        }
        return false;
    }
}
