package defpackage;

import java.util.ArrayList;
public final class q87 {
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

    public q87(defpackage.s87 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q87.<init>(s87, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(q87 q87Var) {
        if (q87Var != null) {
            ArrayList arrayList = q87Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((p87) arrayList2.get(i)).H = ((p87) arrayList.get(i)).H;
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
                int i4 = ((p87) arrayList.get(i2)).f;
                p87 p87Var = (p87) arrayList.get(i2);
                if (p87Var.K && p87Var.h()) {
                    i = p87Var.G;
                } else {
                    i = p87Var.w;
                }
                i3 += i + i4 + ((p87) arrayList.get(i2)).h;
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
                i2 += ((p87) arrayList.get(i)).l(sd2Var) + ((p87) arrayList.get(i)).f + ((p87) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
