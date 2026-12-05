package defpackage;

import android.content.Context;
import android.view.View;
public final class byc extends View {
    public final byte a;
    public final pyc b;

    public byc(pyc pycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pycVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                pycVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, pl.M(36.0f) + pycVar.f0.getMeasuredHeight());
                return;
            default:
                pycVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), pycVar.e.getMeasuredHeight());
                return;
        }
    }
}
