package defpackage;

import java.util.ArrayList;
public final class oh7 {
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

    public oh7(defpackage.qh7 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh7.<init>(qh7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(oh7 oh7Var) {
        if (oh7Var != null) {
            ArrayList arrayList = oh7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((nh7) arrayList2.get(i)).K = ((nh7) arrayList.get(i)).K;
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
                int i4 = ((nh7) arrayList.get(i2)).f;
                nh7 nh7Var = (nh7) arrayList.get(i2);
                if (nh7Var.N && nh7Var.h()) {
                    i = nh7Var.J;
                } else {
                    i = nh7Var.w;
                }
                i3 += i + i4 + ((nh7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(kg2 kg2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((nh7) arrayList.get(i)).l(kg2Var) + ((nh7) arrayList.get(i)).f + ((nh7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
