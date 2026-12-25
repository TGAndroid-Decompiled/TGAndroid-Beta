package defpackage;

import android.util.SparseArray;
public final class ru2 {
    public static final ru2 a;
    public static final ru2[] b;
    ru2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new ru2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static ru2 valueOf(String str) {
        return (ru2) Enum.valueOf(ru2.class, str);
    }

    public static ru2[] values() {
        return (ru2[]) b.clone();
    }
}
