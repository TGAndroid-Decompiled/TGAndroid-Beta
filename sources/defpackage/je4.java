package defpackage;

import android.content.Context;
import android.view.View;
public final class je4 extends l4b {
    public final byte a0;

    public je4(Context context, aw5 aw5Var, byte b) {
        super(context, aw5Var);
        this.a0 = b;
    }

    @Override
    public final boolean H() {
        switch (this.a0) {
            case 0:
            case 1:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 2:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }
}
