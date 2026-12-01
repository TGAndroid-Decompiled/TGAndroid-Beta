package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class dw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {ctb.G6, ctb.u8, ctb.G8, ctb.E8, ctb.F8, ctb.I5, ctb.zj};
    public float d;

    public final int a(int i) {
        return yn2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = ctb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(ctb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(ctb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, ysb ysbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, ctb.v0(i5, ysbVar));
                i4++;
            }
            return;
        }
        if (yn2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = yn2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != ctb.G8 && i6 != ctb.E8 && i6 != ctb.F8 && i6 != (i3 = ctb.I5)) {
                if (i6 == ctb.zj) {
                    sparseIntArray.put(i6, yn2.f(0.5f, i, i2));
                } else if (i6 != ctb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, ctb.v0(i6, ysbVar));
            }
            i4++;
        }
    }
}
