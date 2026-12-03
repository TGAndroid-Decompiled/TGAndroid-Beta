package defpackage;

import android.util.SparseArray;
public final class rr2 {
    public static final rr2 a;
    public static final rr2[] b;
    rr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new rr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static rr2 valueOf(String str) {
        return (rr2) Enum.valueOf(rr2.class, str);
    }

    public static rr2[] values() {
        return (rr2[]) b.clone();
    }
}
