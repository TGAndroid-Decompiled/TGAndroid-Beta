package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class v4b {
    public static final lfa g = new lfa((byte) 6);
    public static final lfa h = new lfa((byte) 7);
    public int d;
    public int e;
    public int f;
    public final u4b[] b = new u4b[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        u4b u4bVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        u4b[] u4bVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            u4bVar = u4bVarArr[i4];
        } else {
            u4bVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        u4bVar.a = i5;
        u4bVar.b = i;
        u4bVar.c = f;
        arrayList.add(u4bVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                u4b u4bVar2 = (u4b) arrayList.get(0);
                int i8 = u4bVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        u4bVarArr[i9] = u4bVar2;
                    }
                } else {
                    u4bVar2.b = i8 - i7;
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
            u4b u4bVar = (u4b) arrayList.get(i3);
            i2 += u4bVar.b;
            if (i2 >= f) {
                return u4bVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((u4b) y40.g(1, arrayList)).c;
    }
}
