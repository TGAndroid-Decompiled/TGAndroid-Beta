package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class e56 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final s56 d;

    public e56(s56 s56Var, Context context) {
        super(context);
        this.d = s56Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        s56 s56Var = this.d;
        int M = (s56Var.S1 - s56Var.u0) - an.M(8.0f);
        int M2 = an.M(36.0f) + getMeasuredHeight();
        int i2 = s56Var.u0;
        int i3 = an.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        boolean z3 = true;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / an.m);
            } else {
                f = 1.0f;
            }
            int i7 = s56Var.u0;
            int i8 = i4 + i7;
            int i9 = an.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i4) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        s56Var.t0.setBounds(0, i4, getMeasuredWidth(), an.M(10.0f) + i5 + an.n);
        s56Var.t0.draw(canvas);
        if (f != 1.0f) {
            ord.q0.setColor(ord.v0(null, ord.b5, false));
            int i10 = s56Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(s56Var.v0, s56Var.u0 + i4, getMeasuredWidth() - s56Var.v0, an.M(24.0f) + i10);
            canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
        }
        if (i > 0) {
            ord.q0.setColor(ord.v0(null, ord.b5, false));
            canvas.drawRect(s56Var.v0, an.m - i, getMeasuredWidth() - s56Var.v0, an.m, ord.q0);
        }
        if (i > an.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (an.B(ord.u0(ord.b5, s56Var.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (an.B(ord.s(ord.u0(ord.m8, s56Var.K0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        an.s3(s56Var.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            s56 s56Var = this.d;
            if (s56Var.S1 != 0 && motionEvent.getY() < s56Var.S1) {
                s56Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.E0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        s56 s56Var = this.d;
        s56Var.T1 = true;
        int i3 = s56Var.v0;
        setPadding(i3, an.m, i3, 0);
        s56Var.T1 = false;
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
