package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class s1a extends ViewGroup {
    public final int a;
    public final t1a b;

    public s1a(t1a t1aVar, Context context) {
        super(context);
        this.b = t1aVar;
        this.a = cm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v1a v1aVar = this.b.w;
        int measuredWidth = v1aVar.getMeasuredWidth();
        int measuredHeight = v1aVar.getMeasuredHeight();
        int i5 = this.a;
        v1aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        v1a v1aVar = this.b.w;
        v1aVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = v1aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), v1aVar.getMeasuredHeight());
    }
}
