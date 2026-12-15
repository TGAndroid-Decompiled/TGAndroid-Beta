package defpackage;

import android.content.Context;
import android.view.View;
public final class t02 extends sd0 {
    public final byte e;

    public t02(byte b, Context context, boolean z) {
        super(context, z);
        this.e = b;
    }

    @Override
    public final void invalidate() {
        switch (this.e) {
            case 1:
                if (bp5.c) {
                    bp5.b.add(this);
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
        int l;
        switch (this.e) {
            case 0:
                int i3 = this.a.n;
                if (i3 == 0) {
                    l = 0;
                } else {
                    l = ds1.l(i3, 1, 20, 24);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(l), 1073741824), i2);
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
                if (bp5.c) {
                    bp5.b.add(this);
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
