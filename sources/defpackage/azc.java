package defpackage;

import android.content.Context;
import android.view.View;
public final class azc extends View {
    public final byte a;
    public final ozc b;

    public azc(ozc ozcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ozcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ozcVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + ozcVar.f0.getMeasuredHeight());
                return;
            default:
                ozcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ozcVar.e.getMeasuredHeight());
                return;
        }
    }
}
