package defpackage;

import android.content.Context;
import android.view.View;
public final class kwc extends View {
    public final byte a;
    public final ywc b;

    public kwc(ywc ywcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ywcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ywc ywcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ywcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, pl.M(36.0f) + ywcVar.f0.getMeasuredHeight());
                return;
            default:
                ywcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ywcVar.e.getMeasuredHeight());
                return;
        }
    }
}
