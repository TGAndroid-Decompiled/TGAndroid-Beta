package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class at extends ch9 implements ax7 {
    public ArrayList i3;
    public xb6 j3;
    public int k3;

    public final void I1() {
        ArrayList arrayList = this.i3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(f96.values()));
        if (mk7.w1(this.k3).R3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((f96) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (duh.a((f96) arrayList.get(i2))) {
                this.j3.g1(i2, nm.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.q5) {
            I1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.q5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.q5);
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
