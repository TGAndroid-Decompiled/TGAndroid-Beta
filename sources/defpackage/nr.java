package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class nr extends tb9 implements jr7 {
    public ArrayList f3;
    public b86 g3;
    public int h3;

    public final void F1() {
        ArrayList arrayList = this.f3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(j56.values()));
        if (fg7.s1(this.h3).M3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((j56) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        c0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (txe.a((j56) arrayList.get(i2))) {
                this.g3.g1(i2, gl.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.k5) {
            F1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.k5);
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
