package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class qu5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final ev5 d;

    public qu5(ev5 ev5Var, Context context) {
        super(context);
        this.d = ev5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        ev5 ev5Var = this.d;
        int M = (ev5Var.T1 - ev5Var.t0) - hl.M(8.0f);
        int M2 = hl.M(36.0f) + getMeasuredHeight();
        int i2 = ev5Var.t0;
        int i3 = hl.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        boolean z3 = true;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / hl.m);
            } else {
                f = 1.0f;
            }
            int i7 = ev5Var.t0;
            int i8 = i4 + i7;
            int i9 = hl.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i4) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        ev5Var.s0.setBounds(0, i4, getMeasuredWidth(), hl.M(10.0f) + i5 + hl.n);
        ev5Var.s0.draw(canvas);
        if (f != 1.0f) {
            xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
            int i10 = ev5Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(ev5Var.u0, ev5Var.t0 + i4, getMeasuredWidth() - ev5Var.u0, hl.M(24.0f) + i10);
            canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
        }
        if (i > 0) {
            xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
            canvas.drawRect(ev5Var.u0, hl.m - i, getMeasuredWidth() - ev5Var.u0, hl.m, xrb.s0);
        }
        if (i > hl.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (hl.B(xrb.v0(xrb.h5, ev5Var.J0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hl.B(xrb.v(xrb.v0(xrb.s8, ev5Var.J0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        hl.o3(ev5Var.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ev5 ev5Var = this.d;
            if (ev5Var.T1 != 0 && motionEvent.getY() < ev5Var.T1) {
                ev5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.J0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        ev5 ev5Var = this.d;
        ev5Var.U1 = true;
        int i3 = ev5Var.u0;
        setPadding(i3, hl.m, i3, 0);
        ev5Var.U1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        this.b = true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.d.U1) {
            return;
        }
        super.requestLayout();
    }
}
