package defpackage;

import android.util.SparseArray;
public final class jq2 {
    public static final jq2 a;
    public static final jq2[] b;
    jq2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new jq2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static jq2 valueOf(String str) {
        return (jq2) Enum.valueOf(jq2.class, str);
    }

    public static jq2[] values() {
        return (jq2[]) b.clone();
    }
}
