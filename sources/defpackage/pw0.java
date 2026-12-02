package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class pw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {xtb.G6, xtb.u8, xtb.G8, xtb.E8, xtb.F8, xtb.I5, xtb.zj};
    public float d;

    public final int a(int i) {
        return lo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = xtb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(xtb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(xtb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, stb stbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, xtb.v0(i5, stbVar));
                i4++;
            }
            return;
        }
        if (lo2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = lo2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != xtb.G8 && i6 != xtb.E8 && i6 != xtb.F8 && i6 != (i3 = xtb.I5)) {
                if (i6 == xtb.zj) {
                    sparseIntArray.put(i6, lo2.f(0.5f, i, i2));
                } else if (i6 != xtb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, xtb.v0(i6, stbVar));
            }
            i4++;
        }
    }
}
