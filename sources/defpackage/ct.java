package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class ct extends rb9 implements ss7 {
    public ArrayList i3;
    public l86 j3;
    public int k3;

    public final void I1() {
        ArrayList arrayList = this.i3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(u56.values()));
        if (gg7.w1(this.k3).R3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((u56) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (f2i.a((u56) arrayList.get(i2))) {
                this.j3.g1(i2, pm.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.q5) {
            I1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.q5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.q5);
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
