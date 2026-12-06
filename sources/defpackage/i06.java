package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i06 extends FrameLayout {
    public final n06 a;

    public i06(n06 n06Var, Context context) {
        super(context);
        this.a = n06Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        n06 n06Var = this.a;
        Drawable drawable = n06Var.h1;
        drawable.setBounds(0, n06Var.q1 - n06Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            n06 n06Var = this.a;
            if (n06Var.q1 != 0 && motionEvent.getY() < n06Var.q1) {
                n06Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - ul.m;
        n06 n06Var = this.a;
        TextView textView = n06Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        j06 j06Var = n06Var.l1;
        ((FrameLayout.LayoutParams) j06Var.getLayoutParams()).topMargin = ul.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = to9.w(55.0f, to9.y(58.0f, n06Var.o1.size(), ul.M(80.0f)) + n06Var.r0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (j06Var.getPaddingTop() != i3) {
            n06Var.p1 = true;
            j06Var.setPadding(0, i3, 0, 0);
            n06Var.p1 = false;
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
