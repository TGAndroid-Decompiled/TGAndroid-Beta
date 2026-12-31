package defpackage;

import android.util.SparseBooleanArray;
public final class il8 {
    public static final rm4 b;
    public static final rm4 c;
    public final t41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            a7i.q(!false);
            sparseBooleanArray.append(i, true);
        }
        a7i.q(!false);
        b = new rm4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            a7i.q(!false);
            sparseBooleanArray2.append(i2, true);
        }
        a7i.q(!false);
        c = new rm4(sparseBooleanArray2);
    }

    public il8(jl8 jl8Var) {
        t41 t41Var = new t41();
        this.a = t41Var;
        t41Var.e(jl8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.c(i);
        }
    }

    public final jl8 b() {
        return new jl8(this.a.g());
    }

    public il8() {
        this.a = new t41();
    }
}
