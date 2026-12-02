package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class tz5 extends FrameLayout {
    public final yz5 a;

    public tz5(yz5 yz5Var, Context context) {
        super(context);
        this.a = yz5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yz5 yz5Var = this.a;
        Drawable drawable = yz5Var.h1;
        drawable.setBounds(0, yz5Var.q1 - yz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            yz5 yz5Var = this.a;
            if (yz5Var.q1 != 0 && motionEvent.getY() < yz5Var.q1) {
                yz5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.C0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - ol.m;
        yz5 yz5Var = this.a;
        TextView textView = yz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        uz5 uz5Var = yz5Var.l1;
        ((FrameLayout.LayoutParams) uz5Var.getLayoutParams()).topMargin = ol.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = dn9.w(55.0f, dn9.y(58.0f, yz5Var.o1.size(), ol.M(80.0f)) + yz5Var.r0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (uz5Var.getPaddingTop() != i3) {
            yz5Var.p1 = true;
            uz5Var.setPadding(0, i3, 0, 0);
            yz5Var.p1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.p1) {
            return;
        }
        super.requestLayout();
    }
}
