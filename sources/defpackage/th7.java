package defpackage;

import java.util.ArrayList;
public final class th7 {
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

    public th7(defpackage.vh7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th7.<init>(vh7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(th7 th7Var) {
        if (th7Var != null) {
            ArrayList arrayList = th7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((sh7) arrayList2.get(i)).K = ((sh7) arrayList.get(i)).K;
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
                int i4 = ((sh7) arrayList.get(i2)).f;
                sh7 sh7Var = (sh7) arrayList.get(i2);
                if (sh7Var.N && sh7Var.h()) {
                    i = sh7Var.J;
                } else {
                    i = sh7Var.w;
                }
                i3 += i + i4 + ((sh7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(dg2 dg2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((sh7) arrayList.get(i)).l(dg2Var) + ((sh7) arrayList.get(i)).f + ((sh7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
