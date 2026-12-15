package defpackage;

import android.util.SparseBooleanArray;
public final class po8 {
    public static final fo4 b;
    public static final fo4 c;
    public final w41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            a7f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        a7f.p(!false);
        b = new fo4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            a7f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        a7f.p(!false);
        c = new fo4(sparseBooleanArray2);
    }

    public po8(qo8 qo8Var) {
        w41 w41Var = new w41();
        this.a = w41Var;
        w41Var.c(qo8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final qo8 b() {
        return new qo8(this.a.f());
    }

    public po8() {
        this.a = new w41();
    }
}
