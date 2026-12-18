package defpackage;

import android.content.Context;
import android.view.View;
public final class hbd extends View {
    public final byte a;
    public final vbd b;

    public hbd(vbd vbdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vbdVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                vbdVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, cm.M(36.0f) + vbdVar.i0.getMeasuredHeight());
                return;
            default:
                vbdVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), vbdVar.e.getMeasuredHeight());
                return;
        }
    }
}
