package defpackage;

import android.util.SparseArray;
public final class gr2 {
    public static final gr2 a;
    public static final gr2[] b;
    gr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new gr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static gr2 valueOf(String str) {
        return (gr2) Enum.valueOf(gr2.class, str);
    }

    public static gr2[] values() {
        return (gr2[]) b.clone();
    }
}
