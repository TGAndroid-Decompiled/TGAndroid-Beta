package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class dqa {
    public static final bqa g = new bqa((byte) 0);
    public static final bqa h = new bqa((byte) 1);
    public int d;
    public int e;
    public int f;
    public final cqa[] b = new cqa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        cqa cqaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        cqa[] cqaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            cqaVar = cqaVarArr[i4];
        } else {
            cqaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        cqaVar.a = i5;
        cqaVar.b = i;
        cqaVar.c = f;
        arrayList.add(cqaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                cqa cqaVar2 = (cqa) arrayList.get(0);
                int i8 = cqaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        cqaVarArr[i9] = cqaVar2;
                    }
                } else {
                    cqaVar2.b = i8 - i7;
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
            cqa cqaVar = (cqa) arrayList.get(i3);
            i2 += cqaVar.b;
            if (i2 >= f) {
                return cqaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((cqa) b10.g(1, arrayList)).c;
    }
}
