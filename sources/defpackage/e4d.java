package defpackage;

import android.content.Context;
import android.view.View;
public final class e4d extends View {
    public final byte a;
    public final s4d b;

    public e4d(s4d s4dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s4dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        s4d s4dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                s4dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + s4dVar.f0.getMeasuredHeight());
                return;
            default:
                s4dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), s4dVar.e.getMeasuredHeight());
                return;
        }
    }
}
