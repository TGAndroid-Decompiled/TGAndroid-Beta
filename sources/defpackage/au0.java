package defpackage;

import android.content.Context;
import android.view.View;
public final class au0 extends zua {
    public final byte a0;

    public au0(Context context, jr5 jr5Var, byte b) {
        super(context, jr5Var);
        this.a0 = b;
    }

    @Override
    public final boolean H() {
        switch (this.a0) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean I() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.I();
        }
    }

    @Override
    public final boolean P() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.P();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            case 4:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }
}
