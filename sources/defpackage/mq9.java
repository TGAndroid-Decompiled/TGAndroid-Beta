package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class mq9 extends ViewGroup {
    public final int a;
    public final nq9 b;

    public mq9(nq9 nq9Var, Context context) {
        super(context);
        this.b = nq9Var;
        this.a = gl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pq9 pq9Var = this.b.w;
        int measuredWidth = pq9Var.getMeasuredWidth();
        int measuredHeight = pq9Var.getMeasuredHeight();
        int i5 = this.a;
        pq9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        pq9 pq9Var = this.b.w;
        pq9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = pq9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), pq9Var.getMeasuredHeight());
    }
}
