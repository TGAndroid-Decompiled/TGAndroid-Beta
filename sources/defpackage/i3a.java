package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class i3a extends ViewGroup {
    public final int a;
    public final j3a b;

    public i3a(j3a j3aVar, Context context) {
        super(context);
        this.b = j3aVar;
        this.a = cn.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        l3a l3aVar = this.b.w;
        int measuredWidth = l3aVar.getMeasuredWidth();
        int measuredHeight = l3aVar.getMeasuredHeight();
        int i5 = this.a;
        l3aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        l3a l3aVar = this.b.w;
        l3aVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = l3aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), l3aVar.getMeasuredHeight());
    }
}
