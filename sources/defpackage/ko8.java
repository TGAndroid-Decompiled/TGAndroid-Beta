package defpackage;

import android.util.SparseBooleanArray;
public final class ko8 {
    public static final cp4 b;
    public static final cp4 c;
    public final e51 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            evh.q(!false);
            sparseBooleanArray.append(i, true);
        }
        evh.q(!false);
        b = new cp4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            evh.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        evh.q(!false);
        c = new cp4(sparseBooleanArray2);
    }

    public ko8(lo8 lo8Var) {
        e51 e51Var = new e51();
        this.a = e51Var;
        e51Var.e(lo8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.c(i);
        }
    }

    public final lo8 b() {
        return new lo8(this.a.h());
    }

    public ko8() {
        this.a = new e51();
    }
}
