package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class qv8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(pv8.a, 0);
        hashMap.put(pv8.b, 1);
        hashMap.put(pv8.c, 2);
        for (pv8 pv8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(pv8Var)).intValue(), pv8Var);
        }
    }

    public static int a(pv8 pv8Var) {
        Integer num = (Integer) b.get(pv8Var);
        if (num != null) {
            return num.intValue();
        }
        lm4.i(pv8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static pv8 b(int i) {
        pv8 pv8Var = (pv8) a.get(i);
        if (pv8Var != null) {
            return pv8Var;
        }
        ji6.j(ss9.j(i, "Unknown Priority for value "));
        return null;
    }
}
