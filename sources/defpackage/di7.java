package defpackage;

import java.util.ArrayList;
public final class di7 {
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

    public di7(defpackage.fi7 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.<init>(fi7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(di7 di7Var) {
        if (di7Var != null) {
            ArrayList arrayList = di7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((ci7) arrayList2.get(i)).K = ((ci7) arrayList.get(i)).K;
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
                int i4 = ((ci7) arrayList.get(i2)).f;
                ci7 ci7Var = (ci7) arrayList.get(i2);
                if (ci7Var.N && ci7Var.h()) {
                    i = ci7Var.J;
                } else {
                    i = ci7Var.w;
                }
                i3 += i + i4 + ((ci7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(lg2 lg2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((ci7) arrayList.get(i)).l(lg2Var) + ((ci7) arrayList.get(i)).f + ((ci7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
