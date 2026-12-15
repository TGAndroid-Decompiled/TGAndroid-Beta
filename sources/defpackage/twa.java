package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class twa {
    public static final kna g = new kna((byte) 3);
    public static final kna h = new kna((byte) 4);
    public int d;
    public int e;
    public int f;
    public final swa[] b = new swa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        swa swaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        swa[] swaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            swaVar = swaVarArr[i4];
        } else {
            swaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        swaVar.a = i5;
        swaVar.b = i;
        swaVar.c = f;
        arrayList.add(swaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                swa swaVar2 = (swa) arrayList.get(0);
                int i8 = swaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        swaVarArr[i9] = swaVar2;
                    }
                } else {
                    swaVar2.b = i8 - i7;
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
            swa swaVar = (swa) arrayList.get(i3);
            i2 += swaVar.b;
            if (i2 >= f) {
                return swaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((swa) o40.h(1, arrayList)).c;
    }
}
