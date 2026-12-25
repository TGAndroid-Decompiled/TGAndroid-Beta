package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class t5b {
    public static final zea g = new zea((byte) 8);
    public static final zea h = new zea((byte) 9);
    public int d;
    public int e;
    public int f;
    public final s5b[] b = new s5b[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        s5b s5bVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        s5b[] s5bVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            s5bVar = s5bVarArr[i4];
        } else {
            s5bVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        s5bVar.a = i5;
        s5bVar.b = i;
        s5bVar.c = f;
        arrayList.add(s5bVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                s5b s5bVar2 = (s5b) arrayList.get(0);
                int i8 = s5bVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        s5bVarArr[i9] = s5bVar2;
                    }
                } else {
                    s5bVar2.b = i8 - i7;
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
            s5b s5bVar = (s5b) arrayList.get(i3);
            i2 += s5bVar.b;
            if (i2 >= f) {
                return s5bVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((s5b) y50.g(1, arrayList)).c;
    }
}
