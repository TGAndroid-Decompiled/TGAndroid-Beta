package defpackage;

import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
public final class c87 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final e87 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    public c87(defpackage.e87 r21, java.lang.Boolean r22, int r23, java.util.ArrayList r24, long r25, android.util.SparseBooleanArray r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c87.<init>(e87, java.lang.Boolean, int, java.util.ArrayList, long, android.util.SparseBooleanArray):void");
    }

    public final c87 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && arrayList2.size() <= 1 && arrayList != null) {
            boolean z = false;
            for (int i = 0; i < arrayList2.size(); i++) {
                a87 a87Var = (a87) arrayList2.get(i);
                if (a87Var != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        a87 a87Var2 = (a87) arrayList.get(i2);
                        if (a87Var2 != null && a87Var.e1() == a87Var2.e1() && a87.B0(a87Var.k) == a87.B0(a87Var2.k)) {
                            arrayList2.set(i, a87Var2);
                            z = true;
                            break;
                        }
                        i2++;
                    }
                }
            }
            if (z) {
                return new c87(this.k, this.a, this.b, arrayList2, this.c, null);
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
                a87 a87Var = (a87) arrayList2.get(i);
                if (this.g.get(a87Var.e1(), false)) {
                    arrayList.add(a87Var);
                }
                i++;
            } else {
                return;
            }
        }
    }
}
