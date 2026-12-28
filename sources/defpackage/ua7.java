package defpackage;

import java.util.ArrayList;
public final class ua7 {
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

    public ua7(defpackage.xa7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua7.<init>(xa7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(ua7 ua7Var) {
        if (ua7Var != null) {
            ArrayList arrayList = ua7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((ta7) arrayList2.get(i)).K = ((ta7) arrayList.get(i)).K;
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
                int i4 = ((ta7) arrayList.get(i2)).f;
                ta7 ta7Var = (ta7) arrayList.get(i2);
                if (ta7Var.N && ta7Var.h()) {
                    i = ta7Var.J;
                } else {
                    i = ta7Var.w;
                }
                i3 += i + i4 + ((ta7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(vd2 vd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((ta7) arrayList.get(i)).l(vd2Var) + ((ta7) arrayList.get(i)).f + ((ta7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
