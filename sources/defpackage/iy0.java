package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class iy0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {ord.A6, ord.o8, ord.A8, ord.y8, ord.z8, ord.C5, ord.rj};
    public float d;

    public final int a(int i) {
        return gr2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = ord.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(ord.q1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(ord.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, krd krdVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, ord.u0(i5, krdVar));
                i4++;
            }
            return;
        }
        if (gr2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = gr2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != ord.A8 && i6 != ord.y8 && i6 != ord.z8 && i6 != (i3 = ord.C5)) {
                if (i6 == ord.rj) {
                    sparseIntArray.put(i6, gr2.f(0.5f, i, i2));
                } else if (i6 != ord.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, ord.u0(i6, krdVar));
            }
            i4++;
        }
    }
}
