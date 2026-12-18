package defpackage;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
public final class ktc extends NestedScrollView {
    public boolean c0;
    public final ltc d0;

    public ktc(ltc ltcVar, Context context) {
        super(context);
        this.d0 = ltcVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.y0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ktc.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d0.y0();
    }

    @Override
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}
