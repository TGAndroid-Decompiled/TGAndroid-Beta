package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class jt9 extends ViewGroup {
    public final int a;
    public final kt9 b;

    public jt9(kt9 kt9Var, Context context) {
        super(context);
        this.b = kt9Var;
        this.a = am.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mt9 mt9Var = this.b.w;
        int measuredWidth = mt9Var.getMeasuredWidth();
        int measuredHeight = mt9Var.getMeasuredHeight();
        int i5 = this.a;
        mt9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        mt9 mt9Var = this.b.w;
        mt9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = mt9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), mt9Var.getMeasuredHeight());
    }
}
