package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class sz5 extends FrameLayout {
    public final xz5 a;

    public sz5(xz5 xz5Var, Context context) {
        super(context);
        this.a = xz5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xz5 xz5Var = this.a;
        Drawable drawable = xz5Var.h1;
        drawable.setBounds(0, xz5Var.q1 - xz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            xz5 xz5Var = this.a;
            if (xz5Var.q1 != 0 && motionEvent.getY() < xz5Var.q1) {
                xz5Var.dismiss();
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
        xz5 xz5Var = this.a;
        TextView textView = xz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        tz5 tz5Var = xz5Var.l1;
        ((FrameLayout.LayoutParams) tz5Var.getLayoutParams()).topMargin = ol.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = cn9.w(55.0f, cn9.y(58.0f, xz5Var.o1.size(), ol.M(80.0f)) + xz5Var.r0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (tz5Var.getPaddingTop() != i3) {
            xz5Var.p1 = true;
            tz5Var.setPadding(0, i3, 0, 0);
            xz5Var.p1 = false;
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
