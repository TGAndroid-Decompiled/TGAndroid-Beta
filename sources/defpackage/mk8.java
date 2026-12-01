package defpackage;

import android.util.SparseBooleanArray;
public final class mk8 {
    public static final km4 b;
    public static final km4 c;
    public final z31 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            x1f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        x1f.p(!false);
        b = new km4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            x1f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        x1f.p(!false);
        c = new km4(sparseBooleanArray2);
    }

    public mk8(nk8 nk8Var) {
        z31 z31Var = new z31();
        this.a = z31Var;
        z31Var.c(nk8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final nk8 b() {
        return new nk8(this.a.f());
    }

    public mk8() {
        this.a = new z31();
    }
}
