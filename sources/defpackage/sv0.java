package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class sv0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {pqb.G6, pqb.u8, pqb.G8, pqb.E8, pqb.F8, pqb.I5, pqb.zj};
    public float d;

    public final int a(int i) {
        return en2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = pqb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(pqb.p1(0.45f, a(i)));
        aVar.H(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.G(a(pqb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, kqb kqbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, pqb.v0(i5, kqbVar));
                i4++;
            }
            return;
        }
        if (en2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int o = en2.o(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != pqb.G8 && i6 != pqb.E8 && i6 != pqb.F8 && i6 != (i3 = pqb.I5)) {
                if (i6 == pqb.zj) {
                    sparseIntArray.put(i6, en2.f(0.5f, i, i2));
                } else if (i6 != pqb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, pqb.v0(i6, kqbVar));
            }
            i4++;
        }
    }
}
