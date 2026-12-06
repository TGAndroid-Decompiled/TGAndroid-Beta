package defpackage;

import java.util.ArrayList;
public final class i97 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final boolean d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    public i97(defpackage.k97 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i97.<init>(k97, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(i97 i97Var) {
        if (i97Var != null) {
            ArrayList arrayList = i97Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((h97) arrayList2.get(i)).H = ((h97) arrayList.get(i)).H;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final int b() {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 < arrayList.size()) {
                int i4 = ((h97) arrayList.get(i2)).f;
                h97 h97Var = (h97) arrayList.get(i2);
                if (h97Var.K && h97Var.h()) {
                    i = h97Var.G;
                } else {
                    i = h97Var.w;
                }
                i3 += i + i4 + ((h97) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(xd2 xd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((h97) arrayList.get(i)).l(xd2Var) + ((h97) arrayList.get(i)).f + ((h97) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
