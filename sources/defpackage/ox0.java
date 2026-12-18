package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class ox0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {j6c.A6, j6c.o8, j6c.A8, j6c.y8, j6c.z8, j6c.C5, j6c.rj};
    public float d;

    public final int a(int i) {
        return lq2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = j6c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(j6c.p1(0.45f, a(i)));
        aVar.J(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.I(a(j6c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, f6c f6cVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, j6c.u0(i5, f6cVar));
                i4++;
            }
            return;
        }
        if (lq2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = lq2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != j6c.A8 && i6 != j6c.y8 && i6 != j6c.z8 && i6 != (i3 = j6c.C5)) {
                if (i6 == j6c.rj) {
                    sparseIntArray.put(i6, lq2.f(0.5f, i, i2));
                } else if (i6 != j6c.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, j6c.u0(i6, f6cVar));
            }
            i4++;
        }
    }
}
