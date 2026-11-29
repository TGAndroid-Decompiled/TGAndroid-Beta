package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class oo9 extends ViewGroup {
    public final int a;
    public final po9 b;

    public oo9(po9 po9Var, Context context) {
        super(context);
        this.b = po9Var;
        this.a = hm.L(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ro9 ro9Var = this.b.w;
        int measuredWidth = ro9Var.getMeasuredWidth();
        int measuredHeight = ro9Var.getMeasuredHeight();
        int i5 = this.a;
        ro9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ro9 ro9Var = this.b.w;
        ro9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = ro9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ro9Var.getMeasuredHeight());
    }
}
