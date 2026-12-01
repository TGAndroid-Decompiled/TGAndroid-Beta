package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class er8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(dr8.a, 0);
        hashMap.put(dr8.b, 1);
        hashMap.put(dr8.c, 2);
        for (dr8 dr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(dr8Var)).intValue(), dr8Var);
        }
    }

    public static int a(dr8 dr8Var) {
        Integer num = (Integer) b.get(dr8Var);
        if (num != null) {
            return num.intValue();
        }
        kk4.h(dr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static dr8 b(int i) {
        dr8 dr8Var = (dr8) a.get(i);
        if (dr8Var != null) {
            return dr8Var;
        }
        te6.j(jm9.j(i, "Unknown Priority for value "));
        return null;
    }
}
