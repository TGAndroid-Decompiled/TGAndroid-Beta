package defpackage;

import android.util.SparseBooleanArray;
public final class lm8 {
    public static final nn4 b;
    public static final nn4 c;
    public final m41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            q4f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        q4f.p(!false);
        b = new nn4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            q4f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        q4f.p(!false);
        c = new nn4(sparseBooleanArray2);
    }

    public lm8(mm8 mm8Var) {
        m41 m41Var = new m41();
        this.a = m41Var;
        m41Var.c(mm8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final mm8 b() {
        return new mm8(this.a.f());
    }

    public lm8() {
        this.a = new m41();
    }
}
