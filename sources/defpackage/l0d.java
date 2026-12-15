package defpackage;

import android.content.Context;
import android.view.View;
public final class l0d extends View {
    public final byte a;
    public final z0d b;

    public l0d(z0d z0dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = z0dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                z0dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + z0dVar.f0.getMeasuredHeight());
                return;
            default:
                z0dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), z0dVar.e.getMeasuredHeight());
                return;
        }
    }
}
