package defpackage;

import android.content.Context;
import android.view.View;
public final class u0d extends View {
    public final byte a;
    public final i1d b;

    public u0d(i1d i1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = i1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                i1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + i1dVar.f0.getMeasuredHeight());
                return;
            default:
                i1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), i1dVar.e.getMeasuredHeight());
                return;
        }
    }
}
