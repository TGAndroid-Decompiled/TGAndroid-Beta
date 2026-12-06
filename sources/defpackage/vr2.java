package defpackage;

import android.util.SparseArray;
public final class vr2 {
    public static final vr2 a;
    public static final vr2[] b;
    vr2 EF0;

    static {
        Enum r0 = new Enum("NOT_SET", 0);
        ?? r1 = new Enum("EVENT_OVERRIDE", 1);
        a = r1;
        b = new vr2[]{r0, r1};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, r0);
        sparseArray.put(5, r1);
    }

    public static vr2 valueOf(String str) {
        return (vr2) Enum.valueOf(vr2.class, str);
    }

    public static vr2[] values() {
        return (vr2[]) b.clone();
    }
}
