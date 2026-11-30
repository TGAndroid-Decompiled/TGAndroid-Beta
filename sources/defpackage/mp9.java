package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class mp9 extends ViewGroup {
    public final int a;
    public final np9 b;

    public mp9(np9 np9Var, Context context) {
        super(context);
        this.b = np9Var;
        this.a = hl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pp9 pp9Var = this.b.w;
        int measuredWidth = pp9Var.getMeasuredWidth();
        int measuredHeight = pp9Var.getMeasuredHeight();
        int i5 = this.a;
        pp9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        pp9 pp9Var = this.b.w;
        pp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = pp9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), pp9Var.getMeasuredHeight());
    }
}
