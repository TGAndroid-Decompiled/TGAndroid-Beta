package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class pq9 extends ViewGroup {
    public final int a;
    public final qq9 b;

    public pq9(qq9 qq9Var, Context context) {
        super(context);
        this.b = qq9Var;
        this.a = gl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sq9 sq9Var = this.b.w;
        int measuredWidth = sq9Var.getMeasuredWidth();
        int measuredHeight = sq9Var.getMeasuredHeight();
        int i5 = this.a;
        sq9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        sq9 sq9Var = this.b.w;
        sq9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = sq9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), sq9Var.getMeasuredHeight());
    }
}
