package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class sp9 extends ViewGroup {
    public final int a;
    public final tp9 b;

    public sp9(tp9 tp9Var, Context context) {
        super(context);
        this.b = tp9Var;
        this.a = pm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vp9 vp9Var = this.b.w;
        int measuredWidth = vp9Var.getMeasuredWidth();
        int measuredHeight = vp9Var.getMeasuredHeight();
        int i5 = this.a;
        vp9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        vp9 vp9Var = this.b.w;
        vp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = vp9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), vp9Var.getMeasuredHeight());
    }
}
