package defpackage;

import android.util.SparseArray;
public final class tu2 {
    public static final tu2 a;
    public static final tu2[] b;
    tu2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new tu2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static tu2 valueOf(String str) {
        return (tu2) Enum.valueOf(tu2.class, str);
    }

    public static tu2[] values() {
        return (tu2[]) b.clone();
    }
}
