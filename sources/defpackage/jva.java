package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class jva {
    public static final v5a g = new v5a((byte) 9);
    public static final v5a h = new v5a((byte) 10);
    public int d;
    public int e;
    public int f;
    public final iva[] b = new iva[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        iva ivaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        iva[] ivaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            ivaVar = ivaVarArr[i4];
        } else {
            ivaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        ivaVar.a = i5;
        ivaVar.b = i;
        ivaVar.c = f;
        arrayList.add(ivaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                iva ivaVar2 = (iva) arrayList.get(0);
                int i8 = ivaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        ivaVarArr[i9] = ivaVar2;
                    }
                } else {
                    ivaVar2.b = i8 - i7;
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
            iva ivaVar = (iva) arrayList.get(i3);
            i2 += ivaVar.b;
            if (i2 >= f) {
                return ivaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((iva) h50.g(1, arrayList)).c;
    }
}
