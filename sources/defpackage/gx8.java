package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class gx8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(fx8.a, 0);
        hashMap.put(fx8.b, 1);
        hashMap.put(fx8.c, 2);
        for (fx8 fx8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(fx8Var)).intValue(), fx8Var);
        }
    }

    public static int a(fx8 fx8Var) {
        Integer num = (Integer) b.get(fx8Var);
        if (num != null) {
            return num.intValue();
        }
        nm4.i(fx8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static fx8 b(int i) {
        fx8 fx8Var = (fx8) a.get(i);
        if (fx8Var != null) {
            return fx8Var;
        }
        vi6.i(nu9.k(i, "Unknown Priority for value "));
        return null;
    }
}
