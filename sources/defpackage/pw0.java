package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
public final class pw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {wtb.G6, wtb.u8, wtb.G8, wtb.E8, wtb.F8, wtb.I5, wtb.zj};
    public float d;

    public final int a(int i) {
        return lo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = wtb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(wtb.p1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(wtb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, rtb rtbVar) {
        int i2;
        int i3;
        int[] iArr = this.c;
        int i4 = 0;
        if (i == 0) {
            while (i4 < iArr.length) {
                int i5 = iArr[i4];
                sparseIntArray.put(i5, wtb.v0(i5, rtbVar));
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
            if (i6 != wtb.G8 && i6 != wtb.E8 && i6 != wtb.F8 && i6 != (i3 = wtb.I5)) {
                if (i6 == wtb.zj) {
                    sparseIntArray.put(i6, lo2.f(0.5f, i, i2));
                } else if (i6 != wtb.u8 && i6 != i3) {
                    sparseIntArray.put(i6, i2);
                } else {
                    sparseIntArray.put(i6, o);
                }
            } else {
                sparseIntArray.put(i6, wtb.v0(i6, rtbVar));
            }
            i4++;
        }
    }
}
