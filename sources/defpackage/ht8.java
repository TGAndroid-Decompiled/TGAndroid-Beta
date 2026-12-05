package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ht8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(gt8.a, 0);
        hashMap.put(gt8.b, 1);
        hashMap.put(gt8.c, 2);
        for (gt8 gt8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(gt8Var)).intValue(), gt8Var);
        }
    }

    public static int a(gt8 gt8Var) {
        Integer num = (Integer) b.get(gt8Var);
        if (num != null) {
            return num.intValue();
        }
        ol4.h(gt8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static gt8 b(int i) {
        gt8 gt8Var = (gt8) a.get(i);
        if (gt8Var != null) {
            return gt8Var;
        }
        zf6.i(io9.j(i, "Unknown Priority for value "));
        return null;
    }
}
