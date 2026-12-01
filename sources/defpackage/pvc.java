package defpackage;

import android.content.Context;
import android.view.View;
public final class pvc extends View {
    public final byte a;
    public final dwc b;

    public pvc(dwc dwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        dwc dwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                dwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, gl.M(36.0f) + dwcVar.f0.getMeasuredHeight());
                return;
            default:
                dwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), dwcVar.e.getMeasuredHeight());
                return;
        }
    }
}
