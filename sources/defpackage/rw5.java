package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class rw5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final gx5 d;

    public rw5(gx5 gx5Var, Context context) {
        super(context);
        this.d = gx5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        gx5 gx5Var = this.d;
        int M = (gx5Var.P1 - gx5Var.r0) - pl.M(8.0f);
        int M2 = pl.M(36.0f) + getMeasuredHeight();
        int i2 = gx5Var.r0;
        int i3 = pl.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        boolean z3 = true;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / pl.m);
            } else {
                f = 1.0f;
            }
            int i7 = gx5Var.r0;
            int i8 = i4 + i7;
            int i9 = pl.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i4) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        gx5Var.q0.setBounds(0, i4, getMeasuredWidth(), pl.M(10.0f) + i5 + pl.n);
        gx5Var.q0.draw(canvas);
        if (f != 1.0f) {
            lvb.s0.setColor(lvb.w0(null, lvb.h5, false));
            int i10 = gx5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(gx5Var.s0, gx5Var.r0 + i4, getMeasuredWidth() - gx5Var.s0, pl.M(24.0f) + i10);
            canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
        }
        if (i > 0) {
            lvb.s0.setColor(lvb.w0(null, lvb.h5, false));
            canvas.drawRect(gx5Var.s0, pl.m - i, getMeasuredWidth() - gx5Var.s0, pl.m, lvb.s0);
        }
        if (i > pl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (pl.B(lvb.v0(lvb.h5, gx5Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pl.B(lvb.v(lvb.v0(lvb.s8, gx5Var.H0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        pl.p3(gx5Var.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            gx5 gx5Var = this.d;
            if (gx5Var.P1 != 0 && motionEvent.getY() < gx5Var.P1) {
                gx5Var.dismiss();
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
        gx5 gx5Var = this.d;
        gx5Var.Q1 = true;
        int i3 = gx5Var.s0;
        setPadding(i3, pl.m, i3, 0);
        gx5Var.Q1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        this.b = true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.d.Q1) {
            return;
        }
        super.requestLayout();
    }
}
