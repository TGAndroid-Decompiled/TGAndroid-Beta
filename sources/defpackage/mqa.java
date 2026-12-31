package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class mqa {
    public static final mx9 g = new mx9((byte) 12);
    public static final mx9 h = new mx9((byte) 13);
    public int d;
    public int e;
    public int f;
    public final lqa[] b = new lqa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        lqa lqaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        lqa[] lqaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            lqaVar = lqaVarArr[i4];
        } else {
            lqaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        lqaVar.a = i5;
        lqaVar.b = i;
        lqaVar.c = f;
        arrayList.add(lqaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                lqa lqaVar2 = (lqa) arrayList.get(0);
                int i8 = lqaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        lqaVarArr[i9] = lqaVar2;
                    }
                } else {
                    lqaVar2.b = i8 - i7;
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
            lqa lqaVar = (lqa) arrayList.get(i3);
            i2 += lqaVar.b;
            if (i2 >= f) {
                return lqaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((lqa) c50.g(1, arrayList)).c;
    }
}
