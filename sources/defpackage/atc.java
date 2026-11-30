package defpackage;

import android.content.Context;
import android.view.View;
public final class atc extends View {
    public final byte a;
    public final otc b;

    public atc(otc otcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                otcVar.a0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, gl.M(36.0f) + otcVar.a0.getMeasuredHeight());
                return;
            default:
                otcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), otcVar.e.getMeasuredHeight());
                return;
        }
    }
}
