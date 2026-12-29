package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class exa {
    public static final k3a g = new k3a((byte) 12);
    public static final k3a h = new k3a((byte) 13);
    public int d;
    public int e;
    public int f;
    public final dxa[] b = new dxa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        dxa dxaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        dxa[] dxaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            dxaVar = dxaVarArr[i4];
        } else {
            dxaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        dxaVar.a = i5;
        dxaVar.b = i;
        dxaVar.c = f;
        arrayList.add(dxaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                dxa dxaVar2 = (dxa) arrayList.get(0);
                int i8 = dxaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        dxaVarArr[i9] = dxaVar2;
                    }
                } else {
                    dxaVar2.b = i8 - i7;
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
            dxa dxaVar = (dxa) arrayList.get(i3);
            i2 += dxaVar.b;
            if (i2 >= f) {
                return dxaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((dxa) h50.g(1, arrayList)).c;
    }
}
