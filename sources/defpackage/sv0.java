package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class sv0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {xrb.G6, xrb.u8, xrb.G8, xrb.E8, xrb.F8, xrb.I5, xrb.zj};
    public float d;

    public final int a(int i) {
        return fn2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = xrb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(xrb.p1(0.45f, a(i)));
        aVar.H(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.G(a(xrb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, trb trbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, xrb.v0(i5, trbVar));
                i4++;
            }
            return;
        }
        if (fn2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = fn2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != xrb.G8 && i6 != xrb.E8 && i6 != xrb.F8 && i6 != (i3 = xrb.I5)) {
                if (i6 == xrb.zj) {
                    sparseIntArray.put(i6, fn2.f(0.5f, i, i2));
                } else if (i6 != xrb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, xrb.v0(i6, trbVar));
            }
            i4++;
        }
    }
}
