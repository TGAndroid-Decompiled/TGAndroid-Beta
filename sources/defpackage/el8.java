package defpackage;

import android.util.SparseBooleanArray;
public final class el8 {
    public static final dn4 b;
    public static final dn4 c;
    public final m41 a;

    static {
        int[] iArr;
        int[] iArr2;
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            v2f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        v2f.p(!false);
        b = new dn4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            v2f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        v2f.p(!false);
        c = new dn4(sparseBooleanArray2);
    }

    public el8(fl8 fl8Var) {
        m41 m41Var = new m41();
        this.a = m41Var;
        m41Var.c(fl8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final fl8 b() {
        return new fl8(this.a.f());
    }

    public el8() {
        this.a = new m41();
    }
}
