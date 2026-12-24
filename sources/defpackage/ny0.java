package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class ny0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {l8c.A6, l8c.o8, l8c.A8, l8c.y8, l8c.z8, l8c.C5, l8c.rj};
    public float d;

    public final int a(int i) {
        return or2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = l8c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(l8c.q1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(l8c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, h8c h8cVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, l8c.u0(i5, h8cVar));
                i4++;
            }
            return;
        }
        if (or2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = or2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != l8c.A8 && i6 != l8c.y8 && i6 != l8c.z8 && i6 != (i3 = l8c.C5)) {
                if (i6 == l8c.rj) {
                    sparseIntArray.put(i6, or2.f(0.5f, i, i2));
                } else if (i6 != l8c.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, l8c.u0(i6, h8cVar));
            }
            i4++;
        }
    }
}
