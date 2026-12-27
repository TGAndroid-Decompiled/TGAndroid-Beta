package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class s19 extends poe {
    public long A0;
    public boolean B0;
    public final r19 C0;
    public final w19 D0;

    public s19(w19 w19Var, Context context) {
        super(context);
        this.D0 = w19Var;
        try {
            Field declaredField = poe.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            r19 r19Var = new r19(this, getContext());
            this.C0 = r19Var;
            declaredField.set(this, r19Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        r19 r19Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (r19Var = this.C0) != null && r19Var.isFinished()) {
                this.B0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                w19 w19Var = this.D0;
                int i2 = w19Var.z1;
                if (i > 0) {
                    if (i2 + 1 < w19Var.m1.size()) {
                        x(w19Var.z1 + 1, true);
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
        int M = an.M(100.0f);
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
