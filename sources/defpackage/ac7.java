package defpackage;

import java.util.ArrayList;
public final class ac7 {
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

    public ac7(defpackage.dc7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac7.<init>(dc7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(ac7 ac7Var) {
        if (ac7Var != null) {
            ArrayList arrayList = ac7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((zb7) arrayList2.get(i)).K = ((zb7) arrayList.get(i)).K;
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
                int i4 = ((zb7) arrayList.get(i2)).f;
                zb7 zb7Var = (zb7) arrayList.get(i2);
                if (zb7Var.N && zb7Var.h()) {
                    i = zb7Var.J;
                } else {
                    i = zb7Var.w;
                }
                i3 += i + i4 + ((zb7) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(wd2 wd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((zb7) arrayList.get(i)).m(wd2Var) + ((zb7) arrayList.get(i)).f + ((zb7) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
