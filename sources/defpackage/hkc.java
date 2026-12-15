package defpackage;

import android.content.Context;
import androidx.core.widget.NestedScrollView;
public final class hkc extends NestedScrollView {
    public boolean W;
    public final ikc a0;

    public hkc(ikc ikcVar, Context context) {
        super(context);
        this.a0 = ikcVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.z0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hkc.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.a0.z0();
    }

    @Override
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }
}
