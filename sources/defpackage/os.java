package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class os extends bi9 implements tw7 {
    public ArrayList f3;
    public cc6 g3;
    public int h3;

    public final void H1() {
        ArrayList arrayList = this.f3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(k96.values()));
        if (pk7.u1(this.h3).P3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((k96) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (m6f.a((k96) arrayList.get(i2))) {
                this.g3.g1(i2, bm.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.p5) {
            H1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.p5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        e0();
    }
}
