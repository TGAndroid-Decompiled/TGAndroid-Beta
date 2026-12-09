package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class qt9 extends ViewGroup {
    public final int a;
    public final rt9 b;

    public qt9(rt9 rt9Var, Context context) {
        super(context);
        this.b = rt9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tt9 tt9Var = this.b.w;
        int measuredWidth = tt9Var.getMeasuredWidth();
        int measuredHeight = tt9Var.getMeasuredHeight();
        int i5 = this.a;
        tt9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        tt9 tt9Var = this.b.w;
        tt9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = tt9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), tt9Var.getMeasuredHeight());
    }
}
