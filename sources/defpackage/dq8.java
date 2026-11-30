package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class dq8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(cq8.a, 0);
        hashMap.put(cq8.b, 1);
        hashMap.put(cq8.c, 2);
        for (cq8 cq8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(cq8Var)).intValue(), cq8Var);
        }
    }

    public static int a(cq8 cq8Var) {
        Integer num = (Integer) b.get(cq8Var);
        if (num != null) {
            return num.intValue();
        }
        oj4.h(cq8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static cq8 b(int i) {
        cq8 cq8Var = (cq8) a.get(i);
        if (cq8Var != null) {
            return cq8Var;
        }
        wd6.i(jl9.j(i, "Unknown Priority for value "));
        return null;
    }
}
