package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class os extends dg9 implements nv7 {
    public ArrayList g3;
    public nb6 h3;
    public int i3;

    public final void G1() {
        ArrayList arrayList = this.g3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(v86.values()));
        if (lj7.s1(this.i3).N3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((v86) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        d0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (e3f.a((v86) arrayList.get(i2))) {
                this.h3.g1(i2, bm.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.m5) {
            G1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.m5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.m5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        d0();
    }
}
