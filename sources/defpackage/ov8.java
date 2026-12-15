package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ov8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(nv8.a, 0);
        hashMap.put(nv8.b, 1);
        hashMap.put(nv8.c, 2);
        for (nv8 nv8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(nv8Var)).intValue(), nv8Var);
        }
    }

    public static int a(nv8 nv8Var) {
        Integer num = (Integer) b.get(nv8Var);
        if (num != null) {
            return num.intValue();
        }
        lm4.i(nv8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static nv8 b(int i) {
        nv8 nv8Var = (nv8) a.get(i);
        if (nv8Var != null) {
            return nv8Var;
        }
        hi6.j(qs9.j(i, "Unknown Priority for value "));
        return null;
    }
}
