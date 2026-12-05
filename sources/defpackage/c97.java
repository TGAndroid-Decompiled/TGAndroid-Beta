package defpackage;

import java.util.ArrayList;
public final class c97 {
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

    public c97(defpackage.e97 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c97.<init>(e97, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(c97 c97Var) {
        if (c97Var != null) {
            ArrayList arrayList = c97Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((b97) arrayList2.get(i)).H = ((b97) arrayList.get(i)).H;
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
                int i4 = ((b97) arrayList.get(i2)).f;
                b97 b97Var = (b97) arrayList.get(i2);
                if (b97Var.K && b97Var.h()) {
                    i = b97Var.G;
                } else {
                    i = b97Var.w;
                }
                i3 += i + i4 + ((b97) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(sd2 sd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((b97) arrayList.get(i)).l(sd2Var) + ((b97) arrayList.get(i)).f + ((b97) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
