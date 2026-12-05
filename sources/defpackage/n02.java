package defpackage;

import android.content.Context;
import android.view.View;
public final class n02 extends hd0 {
    public final byte e;

    public n02(byte b, Context context, boolean z) {
        super(context, z);
        this.e = b;
    }

    @Override
    public final void invalidate() {
        switch (this.e) {
            case 1:
                if (vm5.c) {
                    vm5.b.add(this);
                    return;
                } else {
                    super.invalidate();
                    return;
                }
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.e) {
            case 0:
                int i4 = this.a.n;
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = cq1.i(i4, 1, 20, 24);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(i3), 1073741824), i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.e) {
            case 1:
                if (vm5.c) {
                    vm5.b.add(this);
                    return;
                } else {
                    super.invalidate(i, i2, i3, i4);
                    return;
                }
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
