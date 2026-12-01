package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class hr8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(gr8.a, 0);
        hashMap.put(gr8.b, 1);
        hashMap.put(gr8.c, 2);
        for (gr8 gr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(gr8Var)).intValue(), gr8Var);
        }
    }

    public static int a(gr8 gr8Var) {
        Integer num = (Integer) b.get(gr8Var);
        if (num != null) {
            return num.intValue();
        }
        kk4.h(gr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static gr8 b(int i) {
        gr8 gr8Var = (gr8) a.get(i);
        if (gr8Var != null) {
            return gr8Var;
        }
        ue6.j(mm9.j(i, "Unknown Priority for value "));
        return null;
    }
}
