package defpackage;

import java.util.ArrayList;
public final class q67 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final float d;
    public final ArrayList e = new ArrayList();
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public q67(defpackage.s67 r37, java.lang.CharSequence r38, android.text.TextPaint r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q67.<init>(s67, java.lang.CharSequence, android.text.TextPaint, int):void");
    }

    public final void a(q67 q67Var) {
        if (q67Var != null) {
            ArrayList arrayList = q67Var.e;
            int i = 0;
            while (true) {
                ArrayList arrayList2 = this.e;
                if (i < Math.min(arrayList2.size(), arrayList.size())) {
                    ((p67) arrayList2.get(i)).H = ((p67) arrayList.get(i)).H;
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
            ArrayList arrayList = this.e;
            if (i2 < arrayList.size()) {
                int i4 = ((p67) arrayList.get(i2)).f;
                p67 p67Var = (p67) arrayList.get(i2);
                if (p67Var.K && p67Var.f()) {
                    i = p67Var.G;
                } else {
                    i = p67Var.w;
                }
                i3 += i + i4 + ((p67) arrayList.get(i2)).h;
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int c(id2 id2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                i2 += ((p67) arrayList.get(i)).j(id2Var) + ((p67) arrayList.get(i)).f + ((p67) arrayList.get(i)).h;
                i++;
            } else {
                return i2;
            }
        }
    }
}
