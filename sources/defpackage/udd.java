package defpackage;

import android.content.Context;
import android.view.View;
public final class udd extends View {
    public final byte a;
    public final ied b;

    public udd(ied iedVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = iedVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                iedVar.i0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - cn.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, cn.M(36.0f) + iedVar.i0.getMeasuredHeight());
                return;
            default:
                iedVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), iedVar.e.getMeasuredHeight());
                return;
        }
    }
}
