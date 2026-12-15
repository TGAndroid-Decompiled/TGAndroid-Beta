package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class ax0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {eyb.A6, eyb.o8, eyb.A8, eyb.y8, eyb.z8, eyb.C5, eyb.rj};
    public float d;

    public final int a(int i) {
        return hp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = eyb.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(eyb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(eyb.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, ayb aybVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, eyb.u0(i5, aybVar));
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
            if (i6 != eyb.A8 && i6 != eyb.y8 && i6 != eyb.z8 && i6 != (i3 = eyb.C5)) {
                if (i6 == eyb.rj) {
                    sparseIntArray.put(i6, hp2.f(0.5f, i, i2));
                } else if (i6 != eyb.o8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, eyb.u0(i6, aybVar));
            }
            i4++;
        }
    }
}
