package defpackage;

import java.util.ArrayList;
public final class aa7 {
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

    public aa7(defpackage.ca7 r35, java.lang.CharSequence r36, android.text.TextPaint r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa7.<init>(ca7, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(aa7 aa7Var) {
        if (aa7Var != null) {
            ArrayList arrayList = aa7Var.f;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.f;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((z97) arrayList2.get(i)).H = ((z97) arrayList.get(i)).H;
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
                int i4 = ((z97) arrayList.get(i2)).f;
                z97 z97Var = (z97) arrayList.get(i2);
                if (z97Var.K && z97Var.h()) {
                    i = z97Var.G;
                } else {
                    i = z97Var.w;
                }
                i3 += i + i4 + ((z97) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(ae2 ae2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                i2 += ((z97) arrayList.get(i)).l(ae2Var) + ((z97) arrayList.get(i)).f + ((z97) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
