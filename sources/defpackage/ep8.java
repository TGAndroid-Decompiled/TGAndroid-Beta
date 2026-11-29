package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ep8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(dp8.a, 0);
        hashMap.put(dp8.b, 1);
        hashMap.put(dp8.c, 2);
        for (dp8 dp8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(dp8Var)).intValue(), dp8Var);
        }
    }

    public static int a(dp8 dp8Var) {
        Integer num = (Integer) b.get(dp8Var);
        if (num != null) {
            return num.intValue();
        }
        qj4.i(dp8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static dp8 b(int i) {
        dp8 dp8Var = (dp8) a.get(i);
        if (dp8Var != null) {
            return dp8Var;
        }
        no5.i(mk9.k(i, "Unknown Priority for value "));
        return null;
    }
}
