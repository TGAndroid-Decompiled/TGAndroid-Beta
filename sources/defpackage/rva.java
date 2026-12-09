package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class rva {
    public static final hma g = new hma((byte) 3);
    public static final hma h = new hma((byte) 4);
    public int d;
    public int e;
    public int f;
    public final qva[] b = new qva[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        qva qvaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        qva[] qvaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            qvaVar = qvaVarArr[i4];
        } else {
            qvaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        qvaVar.a = i5;
        qvaVar.b = i;
        qvaVar.c = f;
        arrayList.add(qvaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                qva qvaVar2 = (qva) arrayList.get(0);
                int i8 = qvaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        qvaVarArr[i9] = qvaVar2;
                    }
                } else {
                    qvaVar2.b = i8 - i7;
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
            qva qvaVar = (qva) arrayList.get(i3);
            i2 += qvaVar.b;
            if (i2 >= f) {
                return qvaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((qva) k10.g(1, arrayList)).c;
    }
}
