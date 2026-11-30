package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ay5 extends FrameLayout {
    public final fy5 a;

    public ay5(fy5 fy5Var, Context context) {
        super(context);
        this.a = fy5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        fy5 fy5Var = this.a;
        Drawable drawable = fy5Var.l1;
        drawable.setBounds(0, fy5Var.u1 - fy5Var.t0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            fy5 fy5Var = this.a;
            if (fy5Var.u1 != 0 && motionEvent.getY() < fy5Var.u1) {
                fy5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.I0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - hl.m;
        fy5 fy5Var = this.a;
        TextView textView = fy5Var.r1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        by5 by5Var = fy5Var.p1;
        ((FrameLayout.LayoutParams) by5Var.getLayoutParams()).topMargin = hl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = jl9.v(55.0f, jl9.y(58.0f, fy5Var.s1.size(), hl.M(80.0f)) + fy5Var.t0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (by5Var.getPaddingTop() != i3) {
            fy5Var.t1 = true;
            by5Var.setPadding(0, i3, 0, 0);
            fy5Var.t1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.t1) {
            return;
        }
        super.requestLayout();
    }
}
