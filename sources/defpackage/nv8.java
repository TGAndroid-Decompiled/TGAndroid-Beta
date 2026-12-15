package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class nv8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(mv8.a, 0);
        hashMap.put(mv8.b, 1);
        hashMap.put(mv8.c, 2);
        for (mv8 mv8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(mv8Var)).intValue(), mv8Var);
        }
    }

    public static int a(mv8 mv8Var) {
        Integer num = (Integer) b.get(mv8Var);
        if (num != null) {
            return num.intValue();
        }
        km4.i(mv8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static mv8 b(int i) {
        mv8 mv8Var = (mv8) a.get(i);
        if (mv8Var != null) {
            return mv8Var;
        }
        gi6.j(ps9.j(i, "Unknown Priority for value "));
        return null;
    }
}
