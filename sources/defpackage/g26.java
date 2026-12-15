package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class g26 extends FrameLayout {
    public final l26 a;

    public g26(l26 l26Var, Context context) {
        super(context);
        this.a = l26Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        l26 l26Var = this.a;
        Drawable drawable = l26Var.h1;
        drawable.setBounds(0, l26Var.q1 - l26Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            l26 l26Var = this.a;
            if (l26Var.q1 != 0 && motionEvent.getY() < l26Var.q1) {
                l26Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - bm.m;
        l26 l26Var = this.a;
        TextView textView = l26Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        h26 h26Var = l26Var.l1;
        ((FrameLayout.LayoutParams) h26Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = ms9.v(55.0f, ms9.x(58.0f, l26Var.o1.size(), bm.M(80.0f)) + l26Var.r0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (h26Var.getPaddingTop() != i3) {
            l26Var.p1 = true;
            h26Var.setPadding(0, i3, 0, 0);
            l26Var.p1 = false;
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
