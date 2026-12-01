package defpackage;

import android.content.Context;
import android.view.View;
public final class ovc extends View {
    public final byte a;
    public final cwc b;

    public ovc(cwc cwcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cwcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                cwcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, gl.M(36.0f) + cwcVar.f0.getMeasuredHeight());
                return;
            default:
                cwcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), cwcVar.e.getMeasuredHeight());
                return;
        }
    }
}
