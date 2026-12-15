package defpackage;

import android.util.SparseBooleanArray;
public final class to8 {
    public static final io4 b;
    public static final io4 c;
    public final w41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            m7f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        m7f.p(!false);
        b = new io4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            m7f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        m7f.p(!false);
        c = new io4(sparseBooleanArray2);
    }

    public to8(uo8 uo8Var) {
        w41 w41Var = new w41();
        this.a = w41Var;
        w41Var.c(uo8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final uo8 b() {
        return new uo8(this.a.f());
    }

    public to8() {
        this.a = new w41();
    }
}
