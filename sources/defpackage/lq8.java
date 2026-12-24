package defpackage;

import android.util.SparseBooleanArray;
public final class lq8 {
    public static final go4 b;
    public static final go4 c;
    public final t41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            uaf.p(!false);
            sparseBooleanArray.append(i, true);
        }
        uaf.p(!false);
        b = new go4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            uaf.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        uaf.p(!false);
        c = new go4(sparseBooleanArray2);
    }

    public lq8(mq8 mq8Var) {
        t41 t41Var = new t41();
        this.a = t41Var;
        t41Var.c(mq8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final mq8 b() {
        return new mq8(this.a.f());
    }

    public lq8() {
        this.a = new t41();
    }
}
