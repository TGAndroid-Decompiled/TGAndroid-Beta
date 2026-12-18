package defpackage;

import android.util.SparseBooleanArray;
public final class mv8 {
    public static final bs4 b;
    public static final bs4 c;
    public final n51 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            nif.q(!false);
            sparseBooleanArray.append(i, true);
        }
        nif.q(!false);
        b = new bs4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            nif.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        nif.q(!false);
        c = new bs4(sparseBooleanArray2);
    }

    public mv8(nv8 nv8Var) {
        n51 n51Var = new n51();
        this.a = n51Var;
        n51Var.c(nv8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final nv8 b() {
        return new nv8(this.a.f());
    }

    public mv8() {
        this.a = new n51();
    }
}
