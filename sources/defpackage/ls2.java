package defpackage;

import android.util.SparseArray;
public final class ls2 {
    public static final ls2 a;
    public static final ls2[] b;
    ls2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new ls2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static ls2 valueOf(String str) {
        return (ls2) Enum.valueOf(ls2.class, str);
    }

    public static ls2[] values() {
        return (ls2[]) b.clone();
    }
}
