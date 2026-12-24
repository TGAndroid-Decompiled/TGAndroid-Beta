package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class s6b {
    public static final zfa g = new zfa((byte) 8);
    public static final zfa h = new zfa((byte) 9);
    public int d;
    public int e;
    public int f;
    public final r6b[] b = new r6b[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        r6b r6bVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        r6b[] r6bVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            r6bVar = r6bVarArr[i4];
        } else {
            r6bVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        r6bVar.a = i5;
        r6bVar.b = i;
        r6bVar.c = f;
        arrayList.add(r6bVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                r6b r6bVar2 = (r6b) arrayList.get(0);
                int i8 = r6bVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        r6bVarArr[i9] = r6bVar2;
                    }
                } else {
                    r6bVar2.b = i8 - i7;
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
            r6b r6bVar = (r6b) arrayList.get(i3);
            i2 += r6bVar.b;
            if (i2 >= f) {
                return r6bVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((r6b) y50.g(1, arrayList)).c;
    }
}
