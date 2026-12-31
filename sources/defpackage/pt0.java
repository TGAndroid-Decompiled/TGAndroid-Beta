package defpackage;

import android.content.Context;
import android.view.View;
public final class pt0 extends cqa {
    public final byte a0;

    public pt0(Context context, fo5 fo5Var, byte b) {
        super(context, fo5Var);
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
    public final boolean Q() {
        switch (this.a0) {
            case 0:
                return false;
            default:
                return super.Q();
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
