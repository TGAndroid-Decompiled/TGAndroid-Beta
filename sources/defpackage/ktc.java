package defpackage;

import android.content.Context;
import android.view.View;
public final class ktc extends View {
    public final byte a;
    public final ytc b;

    public ktc(ytc ytcVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ytcVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ytc ytcVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                ytcVar.a0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - hm.L(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, hm.L(36.0f) + ytcVar.a0.getMeasuredHeight());
                return;
            default:
                ytcVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), ytcVar.e.getMeasuredHeight());
                return;
        }
    }
}
