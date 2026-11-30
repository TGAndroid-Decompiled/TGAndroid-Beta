package defpackage;

import android.content.Context;
import android.view.View;
public final class luc extends View {
    public final byte a;
    public final zuc b;

    public luc(zuc zucVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zucVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                zucVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - hl.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, hl.M(36.0f) + zucVar.f0.getMeasuredHeight());
                return;
            default:
                zucVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), zucVar.e.getMeasuredHeight());
                return;
        }
    }
}
