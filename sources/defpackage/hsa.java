package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class hsa {
    public static final fsa g = new fsa((byte) 0);
    public static final fsa h = new fsa((byte) 1);
    public int d;
    public int e;
    public int f;
    public final gsa[] b = new gsa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        gsa gsaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        gsa[] gsaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            gsaVar = gsaVarArr[i4];
        } else {
            gsaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        gsaVar.a = i5;
        gsaVar.b = i;
        gsaVar.c = f;
        arrayList.add(gsaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                gsa gsaVar2 = (gsa) arrayList.get(0);
                int i8 = gsaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        gsaVarArr[i9] = gsaVar2;
                    }
                } else {
                    gsaVar2.b = i8 - i7;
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
            gsa gsaVar = (gsa) arrayList.get(i3);
            i2 += gsaVar.b;
            if (i2 >= f) {
                return gsaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((gsa) m00.g(1, arrayList)).c;
    }
}
