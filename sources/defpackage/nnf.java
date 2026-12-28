package defpackage;

import android.content.Context;
import android.view.View;
public final class nnf extends View {
    public final byte a;
    public final cof b;

    public nnf(cof cofVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cofVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        cof cofVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                cofVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - nm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, nm.M(36.0f) + cofVar.i0.getMeasuredHeight());
                return;
            default:
                cofVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cofVar.e.getMeasuredHeight());
                return;
        }
    }
}
