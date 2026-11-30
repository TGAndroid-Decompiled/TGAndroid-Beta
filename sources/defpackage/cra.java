package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class cra {
    public static final ara g = new ara((byte) 0);
    public static final ara h = new ara((byte) 1);
    public int d;
    public int e;
    public int f;
    public final bra[] b = new bra[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        bra braVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        bra[] braVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            braVar = braVarArr[i4];
        } else {
            braVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        braVar.a = i5;
        braVar.b = i;
        braVar.c = f;
        arrayList.add(braVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                bra braVar2 = (bra) arrayList.get(0);
                int i8 = braVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        braVarArr[i9] = braVar2;
                    }
                } else {
                    braVar2.b = i8 - i7;
                    this.e -= i7;
                }
            } else {
                return;
            }
        }
    }

    public final float b() {
        int i = this.c;
        ArrayList arrayList = this.a;
        if (i != 0) {
            Collections.sort(arrayList, h);
            this.c = 0;
        }
        float f = 0.5f * this.e;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bra braVar = (bra) arrayList.get(i3);
            i2 += braVar.b;
            if (i2 >= f) {
                return braVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((bra) b00.g(1, arrayList)).c;
    }
}
