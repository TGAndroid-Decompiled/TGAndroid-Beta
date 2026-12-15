package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {vxb.A6, vxb.o8, vxb.A8, vxb.y8, vxb.z8, vxb.C5, vxb.rj};
    public float d;

    public final int a(int i) {
        return hp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = vxb.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(vxb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(vxb.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, rxb rxbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, vxb.u0(i5, rxbVar));
                i4++;
            }
            return;
        }
        if (hp2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = hp2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != vxb.A8 && i6 != vxb.y8 && i6 != vxb.z8 && i6 != (i3 = vxb.C5)) {
                if (i6 == vxb.rj) {
                    sparseIntArray.put(i6, hp2.f(0.5f, i, i2));
                } else if (i6 != vxb.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, vxb.u0(i6, rxbVar));
            }
            i4++;
        }
    }
}
