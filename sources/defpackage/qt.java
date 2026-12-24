package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class qt extends uo9 implements f38 {
    public ArrayList i3;
    public di6 j3;
    public int k3;

    public final void H1() {
        ArrayList arrayList = this.i3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(lf6.values()));
        if (pq7.v1(this.k3).R3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((lf6) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (lgf.a((lf6) arrayList.get(i2))) {
                this.j3.g1(i2, cn.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.q5) {
            H1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.q5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.q5);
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
