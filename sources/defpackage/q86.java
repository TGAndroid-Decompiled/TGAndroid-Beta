package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class q86 extends FrameLayout {
    public final v86 a;

    public q86(v86 v86Var, Context context) {
        super(context);
        this.a = v86Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        v86 v86Var = this.a;
        Drawable drawable = v86Var.k1;
        drawable.setBounds(0, v86Var.t1 - v86Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            v86 v86Var = this.a;
            if (v86Var.t1 != 0 && motionEvent.getY() < v86Var.t1) {
                v86Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.D0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - an.m;
        v86 v86Var = this.a;
        TextView textView = v86Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        r86 r86Var = v86Var.o1;
        ((FrameLayout.LayoutParams) r86Var.getLayoutParams()).topMargin = an.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = de9.v(55.0f, de9.x(58.0f, v86Var.r1.size(), an.M(80.0f)) + v86Var.u0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (r86Var.getPaddingTop() != i3) {
            v86Var.s1 = true;
            r86Var.setPadding(0, i3, 0, 0);
            v86Var.s1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.s1) {
            return;
        }
        super.requestLayout();
    }
}
