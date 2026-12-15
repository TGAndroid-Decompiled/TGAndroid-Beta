package defpackage;

import java.util.ArrayList;
public final class bb7 {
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

    public bb7(defpackage.db7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb7.<init>(db7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(bb7 bb7Var) {
        if (bb7Var != null) {
            ArrayList arrayList = bb7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((ab7) arrayList2.get(i)).H = ((ab7) arrayList.get(i)).H;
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
                int i4 = ((ab7) arrayList.get(i2)).f;
                ab7 ab7Var = (ab7) arrayList.get(i2);
                if (ab7Var.K && ab7Var.h()) {
                    i = ab7Var.G;
                } else {
                    i = ab7Var.w;
                }
                i3 += i + i4 + ((ab7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(fe2 fe2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((ab7) arrayList.get(i)).l(fe2Var) + ((ab7) arrayList.get(i)).f + ((ab7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
