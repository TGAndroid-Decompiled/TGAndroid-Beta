package defpackage;

import java.util.ArrayList;
public final class va7 {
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

    public va7(defpackage.xa7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.<init>(xa7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(va7 va7Var) {
        if (va7Var != null) {
            ArrayList arrayList = va7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((ua7) arrayList2.get(i)).H = ((ua7) arrayList.get(i)).H;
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
                int i4 = ((ua7) arrayList.get(i2)).f;
                ua7 ua7Var = (ua7) arrayList.get(i2);
                if (ua7Var.K && ua7Var.h()) {
                    i = ua7Var.G;
                } else {
                    i = ua7Var.w;
                }
                i3 += i + i4 + ((ua7) arrayList.get(i2)).h;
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
                i2 += ((ua7) arrayList.get(i)).l(fe2Var) + ((ua7) arrayList.get(i)).f + ((ua7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
