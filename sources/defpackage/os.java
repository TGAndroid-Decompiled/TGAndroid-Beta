package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class os extends u99 implements kp7 {
    public ArrayList f3;
    public v66 g3;
    public int h3;

    public final void B1() {
        ArrayList arrayList = this.f3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(d46.values()));
        if (ye7.t1(this.h3).N3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((d46) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        c0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (cve.a((d46) arrayList.get(i2))) {
                this.g3.g1(i2, hm.L(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.k5) {
            B1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.k5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.k5);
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
