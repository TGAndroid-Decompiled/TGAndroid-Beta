package defpackage;

import android.util.SparseArray;
import java.util.HashMap;
public abstract class ir8 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(hr8.a, 0);
        hashMap.put(hr8.b, 1);
        hashMap.put(hr8.c, 2);
        for (hr8 hr8Var : hashMap.keySet()) {
            a.append(((Integer) b.get(hr8Var)).intValue(), hr8Var);
        }
    }

    public static int a(hr8 hr8Var) {
        Integer num = (Integer) b.get(hr8Var);
        if (num != null) {
            return num.intValue();
        }
        kk4.h(hr8Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static hr8 b(int i) {
        hr8 hr8Var = (hr8) a.get(i);
        if (hr8Var != null) {
            return hr8Var;
        }
        te6.i(nm9.j(i, "Unknown Priority for value "));
        return null;
    }
}
