package defpackage;

import android.util.SparseArray;
public final class kq2 {
    public static final kq2 a;
    public static final kq2[] b;
    kq2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new kq2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static kq2 valueOf(String str) {
        return (kq2) Enum.valueOf(kq2.class, str);
    }

    public static kq2[] values() {
        return (kq2[]) b.clone();
    }
}
