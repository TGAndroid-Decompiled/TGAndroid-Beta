package defpackage;

import android.util.SparseBooleanArray;
public final class ai8 {
    public static final hl4 b;
    public static final hl4 c;
    public final o31 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            yye.p(!false);
            sparseBooleanArray.append(i, true);
        }
        yye.p(!false);
        b = new hl4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            yye.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        yye.p(!false);
        c = new hl4(sparseBooleanArray2);
    }

    public ai8(bi8 bi8Var) {
        o31 o31Var = new o31();
        this.a = o31Var;
        o31Var.c(bi8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final bi8 b() {
        return new bi8(this.a.f());
    }

    public ai8() {
        this.a = new o31();
    }
}
