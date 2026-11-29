package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class rw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {brb.G6, brb.u8, brb.G8, brb.E8, brb.F8, brb.I5, brb.zj};
    public float d;

    public final int a(int i) {
        return co2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = brb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(brb.p1(0.45f, a(i)));
        aVar.I(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.H(a(brb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, wqb wqbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, brb.v0(i5, wqbVar));
                i4++;
            }
            return;
        }
        if (co2.h(i) < 0.5d) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        int p = co2.p(i2, 60);
        while (i4 < iArr.length) {
            int i6 = iArr[i4];
            if (i6 != brb.G8 && i6 != brb.E8 && i6 != brb.F8 && i6 != (i3 = brb.I5)) {
                if (i6 == brb.zj) {
                    sparseIntArray.put(i6, co2.f(0.5f, i, i2));
                } else if (i6 != brb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, p);
                }
            } else {
                sparseIntArray.put(i6, brb.v0(i6, wqbVar));
            }
            i4++;
        }
    }
}
