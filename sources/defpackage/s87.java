package defpackage;

import java.util.ArrayList;
public final class s87 {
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

    public s87(defpackage.u87 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s87.<init>(u87, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(s87 s87Var) {
        if (s87Var != null) {
            ArrayList arrayList = s87Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((r87) arrayList2.get(i)).H = ((r87) arrayList.get(i)).H;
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
                int i4 = ((r87) arrayList.get(i2)).f;
                r87 r87Var = (r87) arrayList.get(i2);
                if (r87Var.K && r87Var.h()) {
                    i = r87Var.G;
                } else {
                    i = r87Var.w;
                }
                i3 += i + i4 + ((r87) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(td2 td2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((r87) arrayList.get(i)).l(td2Var) + ((r87) arrayList.get(i)).f + ((r87) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
