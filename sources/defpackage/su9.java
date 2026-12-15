package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class su9 extends ViewGroup {
    public final int a;
    public final tu9 b;

    public su9(tu9 tu9Var, Context context) {
        super(context);
        this.b = tu9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vu9 vu9Var = this.b.w;
        int measuredWidth = vu9Var.getMeasuredWidth();
        int measuredHeight = vu9Var.getMeasuredHeight();
        int i5 = this.a;
        vu9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        vu9 vu9Var = this.b.w;
        vu9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = vu9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), vu9Var.getMeasuredHeight());
    }
}
