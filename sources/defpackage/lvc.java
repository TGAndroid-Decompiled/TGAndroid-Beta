package defpackage;

import android.content.Context;
import android.view.View;
public final class lvc extends View {
    public final byte a;
    public final zvc b;

    public lvc(zvc zvcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zvcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        zvc zvcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                zvcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - gl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, gl.M(36.0f) + zvcVar.f0.getMeasuredHeight());
                return;
            default:
                zvcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), zvcVar.e.getMeasuredHeight());
                return;
        }
    }
}
