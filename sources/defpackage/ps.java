package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
public final class ps extends bn9 implements r18 {
    public ArrayList j3;
    public ug6 k3;
    public int l3;

    public final void G1() {
        ArrayList arrayList = this.j3;
        arrayList.clear();
        arrayList.addAll(Arrays.asList(ce6.values()));
        if (ep7.s1(this.l3).N3()) {
            int i = 0;
            while (i < arrayList.size()) {
                if (((ce6) arrayList.get(i)).e) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            }
        }
        getAdapter().f();
        e0();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (ydf.a((ce6) arrayList.get(i2))) {
                this.k3.g1(i2, cm.M(16.0f));
                return;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.m5) {
            G1();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.m5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.m5);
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
