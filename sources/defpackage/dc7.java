package defpackage;

import java.util.ArrayList;
public final class dc7 {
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

    public dc7(defpackage.fc7 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc7.<init>(fc7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(dc7 dc7Var) {
        if (dc7Var != null) {
            ArrayList arrayList = dc7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((cc7) arrayList2.get(i)).H = ((cc7) arrayList.get(i)).H;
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
                int i4 = ((cc7) arrayList.get(i2)).f;
                cc7 cc7Var = (cc7) arrayList.get(i2);
                if (cc7Var.K && cc7Var.h()) {
                    i = cc7Var.G;
                } else {
                    i = cc7Var.w;
                }
                i3 += i + i4 + ((cc7) arrayList.get(i2)).h;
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
                i2 += ((cc7) arrayList.get(i)).l(fe2Var) + ((cc7) arrayList.get(i)).f + ((cc7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
