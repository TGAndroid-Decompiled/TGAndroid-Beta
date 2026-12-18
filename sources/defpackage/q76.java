package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class q76 extends FrameLayout {
    public final v76 a;

    public q76(v76 v76Var, Context context) {
        super(context);
        this.a = v76Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        v76 v76Var = this.a;
        Drawable drawable = v76Var.k1;
        drawable.setBounds(0, v76Var.t1 - v76Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            v76 v76Var = this.a;
            if (v76Var.t1 != 0 && motionEvent.getY() < v76Var.t1) {
                v76Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - cm.m;
        v76 v76Var = this.a;
        TextView textView = v76Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        r76 r76Var = v76Var.o1;
        ((FrameLayout.LayoutParams) r76Var.getLayoutParams()).topMargin = cm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = le9.w(55.0f, le9.y(58.0f, v76Var.r1.size(), cm.M(80.0f)) + v76Var.u0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (r76Var.getPaddingTop() != i3) {
            v76Var.s1 = true;
            r76Var.setPadding(0, i3, 0, 0);
            v76Var.s1 = false;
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
