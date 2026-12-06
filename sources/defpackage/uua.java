package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class uua {
    public static final ena g = new ena((byte) 1);
    public static final ena h = new ena((byte) 2);
    public int d;
    public int e;
    public int f;
    public final tua[] b = new tua[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        tua tuaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        tua[] tuaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            tuaVar = tuaVarArr[i4];
        } else {
            tuaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        tuaVar.a = i5;
        tuaVar.b = i;
        tuaVar.c = f;
        arrayList.add(tuaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                tua tuaVar2 = (tua) arrayList.get(0);
                int i8 = tuaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        tuaVarArr[i9] = tuaVar2;
                    }
                } else {
                    tuaVar2.b = i8 - i7;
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
            tua tuaVar = (tua) arrayList.get(i3);
            i2 += tuaVar.b;
            if (i2 >= f) {
                return tuaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((tua) f10.g(1, arrayList)).c;
    }
}
