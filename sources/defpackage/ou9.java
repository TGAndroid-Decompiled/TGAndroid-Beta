package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ou9 extends ViewGroup {
    public final int a;
    public final pu9 b;

    public ou9(pu9 pu9Var, Context context) {
        super(context);
        this.b = pu9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ru9 ru9Var = this.b.w;
        int measuredWidth = ru9Var.getMeasuredWidth();
        int measuredHeight = ru9Var.getMeasuredHeight();
        int i5 = this.a;
        ru9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ru9 ru9Var = this.b.w;
        ru9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = ru9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ru9Var.getMeasuredHeight());
    }
}
