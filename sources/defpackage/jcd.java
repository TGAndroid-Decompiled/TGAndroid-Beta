package defpackage;

import android.content.Context;
import android.view.View;
public final class jcd extends View {
    public final byte a;
    public final ycd b;

    public jcd(ycd ycdVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ycdVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ycd ycdVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ycdVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, cn.M(36.0f) + ycdVar.i0.getMeasuredHeight());
                return;
            default:
                ycdVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ycdVar.e.getMeasuredHeight());
                return;
        }
    }
}
