package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class d06 extends FrameLayout {
    public final i06 a;

    public d06(i06 i06Var, Context context) {
        super(context);
        this.a = i06Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        i06 i06Var = this.a;
        Drawable drawable = i06Var.h1;
        drawable.setBounds(0, i06Var.q1 - i06Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            i06 i06Var = this.a;
            if (i06Var.q1 != 0 && motionEvent.getY() < i06Var.q1) {
                i06Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - pl.m;
        i06 i06Var = this.a;
        TextView textView = i06Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        e06 e06Var = i06Var.l1;
        ((FrameLayout.LayoutParams) e06Var.getLayoutParams()).topMargin = pl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = io9.v(55.0f, io9.y(58.0f, i06Var.o1.size(), pl.M(80.0f)) + i06Var.r0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (e06Var.getPaddingTop() != i3) {
            i06Var.p1 = true;
            e06Var.setPadding(0, i3, 0, 0);
            i06Var.p1 = false;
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
