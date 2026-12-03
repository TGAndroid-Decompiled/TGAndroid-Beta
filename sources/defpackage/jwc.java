package defpackage;

import android.content.Context;
import android.view.View;
public final class jwc extends View {
    public final byte a;
    public final xwc b;

    public jwc(xwc xwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = xwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        xwc xwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                xwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - ol.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, ol.M(36.0f) + xwcVar.f0.getMeasuredHeight());
                return;
            default:
                xwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), xwcVar.e.getMeasuredHeight());
                return;
        }
    }
}
