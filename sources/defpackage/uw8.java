package defpackage;

import android.util.SparseBooleanArray;
public final class uw8 {
    public static final at4 b;
    public static final at4 c;
    public final h61 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            i4h.q(!false);
            sparseBooleanArray.append(i, true);
        }
        i4h.q(!false);
        b = new at4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            i4h.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        i4h.q(!false);
        c = new at4(sparseBooleanArray2);
    }

    public uw8(vw8 vw8Var) {
        h61 h61Var = new h61();
        this.a = h61Var;
        h61Var.c(vw8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final vw8 b() {
        return new vw8(this.a.f());
    }

    public uw8() {
        this.a = new h61();
    }
}
