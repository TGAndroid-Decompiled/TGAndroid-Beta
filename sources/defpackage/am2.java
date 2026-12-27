package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class am2 {
    public final LinkedHashMap a;

    public am2(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.a = new LinkedHashMap();
                return;
        }
    }

    public final void a(zl2 zl2Var) {
        long[] jArr = zl2Var.e;
        if (jArr.length > 0) {
            Long valueOf = Long.valueOf(jArr[0]);
            LinkedHashMap linkedHashMap = this.a;
            if (!linkedHashMap.containsKey(valueOf)) {
                linkedHashMap.put(Long.valueOf(zl2Var.e[0]), zl2Var);
            }
        }
    }

    public final zl2 b() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (zl2 zl2Var : this.a.values()) {
            arrayList.add(zl2Var.b);
            arrayList2.add(zl2Var.c);
            arrayList3.add(zl2Var.d);
            arrayList4.add(zl2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        i4h.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new zl2(iArr3, q0h.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), q0h.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), q0h.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }
}
