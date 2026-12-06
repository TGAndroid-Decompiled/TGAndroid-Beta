package defpackage;

import android.content.Context;
import android.view.View;
public final class iyc extends View {
    public final byte a;
    public final wyc b;

    public iyc(wyc wycVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                wycVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - ul.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, ul.M(36.0f) + wycVar.f0.getMeasuredHeight());
                return;
            default:
                wycVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), wycVar.e.getMeasuredHeight());
                return;
        }
    }
}
