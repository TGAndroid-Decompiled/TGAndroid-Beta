package defpackage;

import android.util.SparseBooleanArray;
public final class cq8 {
    public static final dp4 b;
    public static final dp4 c;
    public final f51 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            wyh.q(!false);
            sparseBooleanArray.append(i, true);
        }
        wyh.q(!false);
        b = new dp4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            wyh.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        wyh.q(!false);
        c = new dp4(sparseBooleanArray2);
    }

    public cq8(dq8 dq8Var) {
        f51 f51Var = new f51();
        this.a = f51Var;
        f51Var.e(dq8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.c(i);
        }
    }

    public final dq8 b() {
        return new dq8(this.a.h());
    }

    public cq8() {
        this.a = new f51();
    }
}
