package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class lva {
    public static final ama g = new ama((byte) 3);
    public static final ama h = new ama((byte) 4);
    public int d;
    public int e;
    public int f;
    public final kva[] b = new kva[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        kva kvaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        kva[] kvaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            kvaVar = kvaVarArr[i4];
        } else {
            kvaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        kvaVar.a = i5;
        kvaVar.b = i;
        kvaVar.c = f;
        arrayList.add(kvaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                kva kvaVar2 = (kva) arrayList.get(0);
                int i8 = kvaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        kvaVarArr[i9] = kvaVar2;
                    }
                } else {
                    kvaVar2.b = i8 - i7;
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
            kva kvaVar = (kva) arrayList.get(i3);
            i2 += kvaVar.b;
            if (i2 >= f) {
                return kvaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((kva) j10.g(1, arrayList)).c;
    }
}
