package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class k16 extends FrameLayout {
    public final p16 a;

    public k16(p16 p16Var, Context context) {
        super(context);
        this.a = p16Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        p16 p16Var = this.a;
        Drawable drawable = p16Var.h1;
        drawable.setBounds(0, p16Var.q1 - p16Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p16 p16Var = this.a;
            if (p16Var.q1 != 0 && motionEvent.getY() < p16Var.q1) {
                p16Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - am.m;
        p16 p16Var = this.a;
        TextView textView = p16Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        l16 l16Var = p16Var.l1;
        ((FrameLayout.LayoutParams) l16Var.getLayoutParams()).topMargin = am.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = gp9.w(55.0f, gp9.y(58.0f, p16Var.o1.size(), am.M(80.0f)) + p16Var.r0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (l16Var.getPaddingTop() != i3) {
            p16Var.p1 = true;
            l16Var.setPadding(0, i3, 0, 0);
            p16Var.p1 = false;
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
