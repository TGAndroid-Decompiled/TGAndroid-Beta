package defpackage;

import android.util.SparseArray;
public final class js2 {
    public static final js2 a;
    public static final js2[] b;
    js2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new js2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static js2 valueOf(String str) {
        return (js2) Enum.valueOf(js2.class, str);
    }

    public static js2[] values() {
        return (js2[]) b.clone();
    }
}
