package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class eo9 extends ViewGroup {
    public final int a;
    public final fo9 b;

    public eo9(fo9 fo9Var, Context context) {
        super(context);
        this.b = fo9Var;
        this.a = gl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ho9 ho9Var = this.b.w;
        int measuredWidth = ho9Var.getMeasuredWidth();
        int measuredHeight = ho9Var.getMeasuredHeight();
        int i5 = this.a;
        ho9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ho9 ho9Var = this.b.w;
        ho9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = ho9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ho9Var.getMeasuredHeight());
    }
}
