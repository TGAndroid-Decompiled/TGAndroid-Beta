package defpackage;

import java.util.ArrayList;
import java.util.Collections;
public final class ata {
    public static final ysa g = new ysa((byte) 0);
    public static final ysa h = new ysa((byte) 1);
    public int d;
    public int e;
    public int f;
    public final zsa[] b = new zsa[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(float f, int i) {
        zsa zsaVar;
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i3 = this.f;
        zsa[] zsaVarArr = this.b;
        if (i3 > 0) {
            int i4 = i3 - 1;
            this.f = i4;
            zsaVar = zsaVarArr[i4];
        } else {
            zsaVar = new Object();
        }
        int i5 = this.d;
        this.d = i5 + 1;
        zsaVar.a = i5;
        zsaVar.b = i;
        zsaVar.c = f;
        arrayList.add(zsaVar);
        this.e += i;
        while (true) {
            int i6 = this.e;
            if (i6 > 2000) {
                int i7 = i6 - 2000;
                zsa zsaVar2 = (zsa) arrayList.get(0);
                int i8 = zsaVar2.b;
                if (i8 <= i7) {
                    this.e -= i8;
                    arrayList.remove(0);
                    int i9 = this.f;
                    if (i9 < 5) {
                        this.f = i9 + 1;
                        zsaVarArr[i9] = zsaVar2;
                    }
                } else {
                    zsaVar2.b = i8 - i7;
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
            zsa zsaVar = (zsa) arrayList.get(i3);
            i2 += zsaVar.b;
            if (i2 >= f) {
                return zsaVar.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((zsa) a10.g(1, arrayList)).c;
    }
}
