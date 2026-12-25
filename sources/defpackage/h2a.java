package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class h2a extends ViewGroup {
    public final int a;
    public final i2a b;

    public h2a(i2a i2aVar, Context context) {
        super(context);
        this.b = i2aVar;
        this.a = cn.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k2a k2aVar = this.b.w;
        int measuredWidth = k2aVar.getMeasuredWidth();
        int measuredHeight = k2aVar.getMeasuredHeight();
        int i5 = this.a;
        k2aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        k2a k2aVar = this.b.w;
        k2aVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = k2aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), k2aVar.getMeasuredHeight());
    }
}
