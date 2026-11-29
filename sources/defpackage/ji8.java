package defpackage;

import android.util.SparseBooleanArray;
public final class ji8 {
    public static final pl4 b;
    public static final pl4 c;
    public final n41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            kze.p(!false);
            sparseBooleanArray.append(i, true);
        }
        kze.p(!false);
        b = new pl4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            kze.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        kze.p(!false);
        c = new pl4(sparseBooleanArray2);
    }

    public ji8(ki8 ki8Var) {
        n41 n41Var = new n41();
        this.a = n41Var;
        n41Var.c(ki8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final ki8 b() {
        return new ki8(this.a.g());
    }

    public ji8() {
        this.a = new n41();
    }
}
