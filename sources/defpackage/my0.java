package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class my0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {d7c.A6, d7c.o8, d7c.A8, d7c.y8, d7c.z8, d7c.C5, d7c.rj};
    public float d;

    public final int a(int i) {
        return mr2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = d7c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(d7c.q1(0.45f, a(i)));
        aVar.M(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.L(a(d7c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, z6c z6cVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, d7c.u0(i5, z6cVar));
                i4++;
            }
            return;
        }
        if (mr2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = mr2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != d7c.A8 && i6 != d7c.y8 && i6 != d7c.z8 && i6 != (i3 = d7c.C5)) {
                if (i6 == d7c.rj) {
                    sparseIntArray.put(i6, mr2.f(0.5f, i, i2));
                } else if (i6 != d7c.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, d7c.u0(i6, z6cVar));
            }
            i4++;
        }
    }
}
