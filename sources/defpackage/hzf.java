package defpackage;

import android.content.Context;
import android.view.View;
public final class hzf extends View {
    public final byte a;
    public final wzf b;

    public hzf(wzf wzfVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wzfVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wzf wzfVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                wzfVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, pm.M(36.0f) + wzfVar.i0.getMeasuredHeight());
                return;
            default:
                wzfVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), wzfVar.e.getMeasuredHeight());
                return;
        }
    }
}
