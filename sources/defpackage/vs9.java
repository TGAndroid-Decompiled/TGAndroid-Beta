package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class vs9 extends ViewGroup {
    public final int a;
    public final ws9 b;

    public vs9(ws9 ws9Var, Context context) {
        super(context);
        this.b = ws9Var;
        this.a = ul.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ys9 ys9Var = this.b.w;
        int measuredWidth = ys9Var.getMeasuredWidth();
        int measuredHeight = ys9Var.getMeasuredHeight();
        int i5 = this.a;
        ys9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ys9 ys9Var = this.b.w;
        ys9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = ys9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ys9Var.getMeasuredHeight());
    }
}
