package defpackage;

import java.util.ArrayList;
public final class na7 {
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

    public na7(defpackage.pa7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na7.<init>(pa7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(na7 na7Var) {
        if (na7Var != null) {
            ArrayList arrayList = na7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((ma7) arrayList2.get(i)).H = ((ma7) arrayList.get(i)).H;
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
                int i4 = ((ma7) arrayList.get(i2)).f;
                ma7 ma7Var = (ma7) arrayList.get(i2);
                if (ma7Var.K && ma7Var.h()) {
                    i = ma7Var.G;
                } else {
                    i = ma7Var.w;
                }
                i3 += i + i4 + ((ma7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(ce2 ce2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((ma7) arrayList.get(i)).l(ce2Var) + ((ma7) arrayList.get(i)).f + ((ma7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
