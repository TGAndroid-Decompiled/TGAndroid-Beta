package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class tu8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(su8.a, 0);
        hashMap.put(su8.b, 1);
        hashMap.put(su8.c, 2);
        for (su8 su8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(su8Var)).intValue(), su8Var);
        }
    }

    public static int a(su8 su8Var) {
        Integer num = (Integer) b.get(su8Var);
        if (num != null) {
            return num.intValue();
        }
        ul4.i(su8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static su8 b(int i) {
        su8 su8Var = (su8) a.get(i);
        if (su8Var != null) {
            return su8Var;
        }
        jh6.j(op9.k(i, "Unknown Priority for value "));
        return null;
    }
}
