package defpackage;

import android.content.Context;
import android.view.View;
public final class tyc extends View {
    public final byte a;
    public final hzc b;

    public tyc(hzc hzcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hzcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                hzcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - am.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, am.M(36.0f) + hzcVar.f0.getMeasuredHeight());
                return;
            default:
                hzcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), hzcVar.e.getMeasuredHeight());
                return;
        }
    }
}
