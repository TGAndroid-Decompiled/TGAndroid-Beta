package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class gsa {
    public static final esa g = new esa((byte) 0);
    public static final esa h = new esa((byte) 1);
    public int d;
    public int e;
    public int f;
    public final fsa[] b = new fsa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        fsa fsaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        fsa[] fsaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            fsaVar = fsaVarArr[i4];
        } else {
            fsaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        fsaVar.a = i5;
        fsaVar.b = i;
        fsaVar.c = f;
        arrayList.add(fsaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                fsa fsaVar2 = (fsa) arrayList.get(0);
                int i8 = fsaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        fsaVarArr[i9] = fsaVar2;
                    }
                } else {
                    fsaVar2.b = i8 - i7;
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
            fsa fsaVar = (fsa) arrayList.get(i3);
            i2 += fsaVar.b;
            if (i2 >= f) {
                return fsaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((fsa) m00.g(1, arrayList)).c;
    }
}
