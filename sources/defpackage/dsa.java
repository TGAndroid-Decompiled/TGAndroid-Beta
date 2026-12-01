package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class dsa {
    public static final bsa g = new bsa((byte) 0);
    public static final bsa h = new bsa((byte) 1);
    public int d;
    public int e;
    public int f;
    public final csa[] b = new csa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        csa csaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        csa[] csaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            csaVar = csaVarArr[i4];
        } else {
            csaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        csaVar.a = i5;
        csaVar.b = i;
        csaVar.c = f;
        arrayList.add(csaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                csa csaVar2 = (csa) arrayList.get(0);
                int i8 = csaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        csaVarArr[i9] = csaVar2;
                    }
                } else {
                    csaVar2.b = i8 - i7;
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
            csa csaVar = (csa) arrayList.get(i3);
            i2 += csaVar.b;
            if (i2 >= f) {
                return csaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((csa) m00.g(1, arrayList)).c;
    }
}
