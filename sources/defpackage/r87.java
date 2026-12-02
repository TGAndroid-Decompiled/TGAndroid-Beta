package defpackage;

import java.util.ArrayList;
public final class r87 {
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

    public r87(defpackage.t87 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r87.<init>(t87, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(r87 r87Var) {
        if (r87Var != null) {
            ArrayList arrayList = r87Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((q87) arrayList2.get(i)).H = ((q87) arrayList.get(i)).H;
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
                int i4 = ((q87) arrayList.get(i2)).f;
                q87 q87Var = (q87) arrayList.get(i2);
                if (q87Var.K && q87Var.h()) {
                    i = q87Var.G;
                } else {
                    i = q87Var.w;
                }
                i3 += i + i4 + ((q87) arrayList.get(i2)).h;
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
                i2 += ((q87) arrayList.get(i)).l(sd2Var) + ((q87) arrayList.get(i)).f + ((q87) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
