package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class b3a extends ViewGroup {
    public final int a;
    public final c3a b;

    public b3a(c3a c3aVar, Context context) {
        super(context);
        this.b = c3aVar;
        this.a = an.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e3a e3aVar = this.b.w;
        int measuredWidth = e3aVar.getMeasuredWidth();
        int measuredHeight = e3aVar.getMeasuredHeight();
        int i5 = this.a;
        e3aVar.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        e3a e3aVar = this.b.w;
        e3aVar.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = e3aVar.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), e3aVar.getMeasuredHeight());
    }
}
