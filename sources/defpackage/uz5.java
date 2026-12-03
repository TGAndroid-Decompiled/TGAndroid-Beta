package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class uz5 extends FrameLayout {
    public final zz5 a;

    public uz5(zz5 zz5Var, Context context) {
        super(context);
        this.a = zz5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        zz5 zz5Var = this.a;
        Drawable drawable = zz5Var.h1;
        drawable.setBounds(0, zz5Var.q1 - zz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zz5 zz5Var = this.a;
            if (zz5Var.q1 != 0 && motionEvent.getY() < zz5Var.q1) {
                zz5Var.dismiss();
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
        zz5 zz5Var = this.a;
        TextView textView = zz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        vz5 vz5Var = zz5Var.l1;
        ((FrameLayout.LayoutParams) vz5Var.getLayoutParams()).topMargin = pl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = ep9.v(55.0f, ep9.x(58.0f, zz5Var.o1.size(), pl.M(80.0f)) + zz5Var.r0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (vz5Var.getPaddingTop() != i3) {
            zz5Var.p1 = true;
            vz5Var.setPadding(0, i3, 0, 0);
            zz5Var.p1 = false;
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
