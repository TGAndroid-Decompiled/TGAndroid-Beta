package defpackage;

import android.util.SparseArray;
public final class hq2 {
    public static final hq2 a;
    public static final hq2[] b;
    hq2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new hq2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static hq2 valueOf(String str) {
        return (hq2) Enum.valueOf(hq2.class, str);
    }

    public static hq2[] values() {
        return (hq2[]) b.clone();
    }
}
