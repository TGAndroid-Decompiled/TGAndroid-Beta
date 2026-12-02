package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class gr9 extends ViewGroup {
    public final int a;
    public final hr9 b;

    public gr9(hr9 hr9Var, Context context) {
        super(context);
        this.b = hr9Var;
        this.a = ol.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jr9 jr9Var = this.b.w;
        int measuredWidth = jr9Var.getMeasuredWidth();
        int measuredHeight = jr9Var.getMeasuredHeight();
        int i5 = this.a;
        jr9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        jr9 jr9Var = this.b.w;
        jr9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = jr9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), jr9Var.getMeasuredHeight());
    }
}
