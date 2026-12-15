package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class kv8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(jv8.a, 0);
        hashMap.put(jv8.b, 1);
        hashMap.put(jv8.c, 2);
        for (jv8 jv8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(jv8Var)).intValue(), jv8Var);
        }
    }

    public static int a(jv8 jv8Var) {
        Integer num = (Integer) b.get(jv8Var);
        if (num != null) {
            return num.intValue();
        }
        im4.i(jv8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static jv8 b(int i) {
        jv8 jv8Var = (jv8) a.get(i);
        if (jv8Var != null) {
            return jv8Var;
        }
        ei6.j(ms9.j(i, "Unknown Priority for value "));
        return null;
    }
}
