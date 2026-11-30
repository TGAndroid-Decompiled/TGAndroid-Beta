package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class or extends ra9 implements hq7 {
    public ArrayList f3;
    public e76 g3;
    public int h3;

    public final void C1() {
        ArrayList arrayList = this.f3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(l46.values()));
        if (ef7.s1(this.h3).M3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((l46) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        c0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (kwe.a((l46) arrayList.get(i2))) {
                this.g3.g1(i2, hl.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.k5) {
            C1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.k5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c0();
    }
}
