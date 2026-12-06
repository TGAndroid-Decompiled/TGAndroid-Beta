package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class nt8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(mt8.a, 0);
        hashMap.put(mt8.b, 1);
        hashMap.put(mt8.c, 2);
        for (mt8 mt8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(mt8Var)).intValue(), mt8Var);
        }
    }

    public static int a(mt8 mt8Var) {
        Integer num = (Integer) b.get(mt8Var);
        if (num != null) {
            return num.intValue();
        }
        ql4.h(mt8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static mt8 b(int i) {
        mt8 mt8Var = (mt8) a.get(i);
        if (mt8Var != null) {
            return mt8Var;
        }
        eg6.i(to9.k(i, "Unknown Priority for value "));
        return null;
    }
}
