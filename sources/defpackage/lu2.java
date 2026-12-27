package defpackage;

import android.util.SparseArray;
public final class lu2 {
    public static final lu2 a;
    public static final lu2[] b;
    lu2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new lu2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static lu2 valueOf(String str) {
        return (lu2) Enum.valueOf(lu2.class, str);
    }

    public static lu2[] values() {
        return (lu2[]) b.clone();
    }
}
