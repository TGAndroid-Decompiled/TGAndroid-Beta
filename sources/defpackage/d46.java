package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class d46 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final r46 d;

    public d46(r46 r46Var, Context context) {
        super(context);
        this.d = r46Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        r46 r46Var = this.d;
        int M = (r46Var.S1 - r46Var.u0) - cm.M(8.0f);
        int M2 = cm.M(36.0f) + getMeasuredHeight();
        int i2 = r46Var.u0;
        int i3 = cm.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        boolean z3 = true;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / cm.m);
            } else {
                f = 1.0f;
            }
            int i7 = r46Var.u0;
            int i8 = i4 + i7;
            int i9 = cm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i4) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        r46Var.t0.setBounds(0, i4, getMeasuredWidth(), cm.M(10.0f) + i5 + cm.n);
        r46Var.t0.draw(canvas);
        if (f != 1.0f) {
            j6c.q0.setColor(j6c.v0(null, j6c.b5, false));
            int i10 = r46Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(r46Var.v0, r46Var.u0 + i4, getMeasuredWidth() - r46Var.v0, cm.M(24.0f) + i10);
            canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
        }
        if (i > 0) {
            j6c.q0.setColor(j6c.v0(null, j6c.b5, false));
            canvas.drawRect(r46Var.v0, cm.m - i, getMeasuredWidth() - r46Var.v0, cm.m, j6c.q0);
        }
        if (i > cm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (cm.B(j6c.u0(j6c.b5, r46Var.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cm.B(j6c.s(j6c.u0(j6c.m8, r46Var.K0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        cm.q3(r46Var.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            r46 r46Var = this.d;
            if (r46Var.S1 != 0 && motionEvent.getY() < r46Var.S1) {
                r46Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.D0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        r46 r46Var = this.d;
        r46Var.T1 = true;
        int i3 = r46Var.v0;
        setPadding(i3, cm.m, i3, 0);
        r46Var.T1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        this.b = true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.d.T1) {
            return;
        }
        super.requestLayout();
    }
}
