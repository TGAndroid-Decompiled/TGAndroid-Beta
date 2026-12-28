package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ev8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(dv8.a, 0);
        hashMap.put(dv8.b, 1);
        hashMap.put(dv8.c, 2);
        for (dv8 dv8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(dv8Var)).intValue(), dv8Var);
        }
    }

    public static int a(dv8 dv8Var) {
        Integer num = (Integer) b.get(dv8Var);
        if (num != null) {
            return num.intValue();
        }
        fn4.f(dv8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static dv8 b(int i) {
        dv8 dv8Var = (dv8) a.get(i);
        if (dv8Var != null) {
            return dv8Var;
        }
        ji6.l(emb.j(i, "Unknown Priority for value "));
        return null;
    }
}
