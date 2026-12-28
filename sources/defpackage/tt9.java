package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class tt9 extends ViewGroup {
    public final int a;
    public final ut9 b;

    public tt9(ut9 ut9Var, Context context) {
        super(context);
        this.b = ut9Var;
        this.a = nm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wt9 wt9Var = this.b.w;
        int measuredWidth = wt9Var.getMeasuredWidth();
        int measuredHeight = wt9Var.getMeasuredHeight();
        int i5 = this.a;
        wt9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        wt9 wt9Var = this.b.w;
        wt9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = wt9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), wt9Var.getMeasuredHeight());
    }
}
