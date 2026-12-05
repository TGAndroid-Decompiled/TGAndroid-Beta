package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class ks9 extends ViewGroup {
    public final int a;
    public final ls9 b;

    public ks9(ls9 ls9Var, Context context) {
        super(context);
        this.b = ls9Var;
        this.a = pl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ns9 ns9Var = this.b.w;
        int measuredWidth = ns9Var.getMeasuredWidth();
        int measuredHeight = ns9Var.getMeasuredHeight();
        int i5 = this.a;
        ns9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ns9 ns9Var = this.b.w;
        ns9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = ns9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ns9Var.getMeasuredHeight());
    }
}
