package defpackage;

import android.util.SparseBooleanArray;
public final class sm8 {
    public static final on4 b;
    public static final on4 c;
    public final r41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            u4f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        u4f.p(!false);
        b = new on4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            u4f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        u4f.p(!false);
        c = new on4(sparseBooleanArray2);
    }

    public sm8(tm8 tm8Var) {
        r41 r41Var = new r41();
        this.a = r41Var;
        r41Var.c(tm8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final tm8 b() {
        return new tm8(this.a.g());
    }

    public sm8() {
        this.a = new r41();
    }
}
