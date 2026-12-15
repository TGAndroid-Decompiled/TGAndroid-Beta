package defpackage;

import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
public final class db7 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final fb7 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    public db7(defpackage.fb7 r21, java.lang.Boolean r22, int r23, java.util.ArrayList r24, long r25, android.util.SparseBooleanArray r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db7.<init>(fb7, java.lang.Boolean, int, java.util.ArrayList, long, android.util.SparseBooleanArray):void");
    }

    public final db7 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && arrayList2.size() <= 1 && arrayList != null) {
            boolean z = false;
            for (int i = 0; i < arrayList2.size(); i++) {
                bb7 bb7Var = (bb7) arrayList2.get(i);
                if (bb7Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        bb7 bb7Var2 = (bb7) arrayList.get(i2);
                        if (bb7Var2 != null && bb7Var.f1() == bb7Var2.f1() && bb7.B0(bb7Var.k) == bb7.B0(bb7Var2.k)) {
                            arrayList2.set(i, bb7Var2);
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
            }
            if (z) {
                return new db7(this.k, this.a, this.b, arrayList2, this.c, null);
            }
            return null;
        }
        return null;
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                bb7 bb7Var = (bb7) arrayList2.get(i);
                if (this.g.get(bb7Var.f1(), false)) {
                    arrayList.add(bb7Var);
                }
                i++;
            } else {
                return;
            }
        }
    }
}
