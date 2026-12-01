package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class qq9 extends ViewGroup {
    public final int a;
    public final rq9 b;

    public qq9(rq9 rq9Var, Context context) {
        super(context);
        this.b = rq9Var;
        this.a = gl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tq9 tq9Var = this.b.w;
        int measuredWidth = tq9Var.getMeasuredWidth();
        int measuredHeight = tq9Var.getMeasuredHeight();
        int i5 = this.a;
        tq9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        tq9 tq9Var = this.b.w;
        tq9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = tq9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), tq9Var.getMeasuredHeight());
    }
}
