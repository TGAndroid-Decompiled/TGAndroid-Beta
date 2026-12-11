package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ku8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(ju8.a, 0);
        hashMap.put(ju8.b, 1);
        hashMap.put(ju8.c, 2);
        for (ju8 ju8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(ju8Var)).intValue(), ju8Var);
        }
    }

    public static int a(ju8 ju8Var) {
        Integer num = (Integer) b.get(ju8Var);
        if (num != null) {
            return num.intValue();
        }
        ul4.h(ju8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static ju8 b(int i) {
        ju8 ju8Var = (ju8) a.get(i);
        if (ju8Var != null) {
            return ju8Var;
        }
        ih6.i(gp9.k(i, "Unknown Priority for value "));
        return null;
    }
}
