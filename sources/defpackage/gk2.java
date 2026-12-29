package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class gk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public gk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            x96 x96Var = (x96) entry.getValue();
            List list = (List) this.a.get(x96Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(x96Var, list);
            }
            list.add((hk2) entry.getKey());
        }
    }

    public static void a(List list, ha6 ha6Var, x96 x96Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                hk2 hk2Var = (hk2) list.get(size);
                Method method = hk2Var.b;
                try {
                    byte b = hk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, ha6Var, x96Var);
                            }
                        } else {
                            method.invoke(obj, ha6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    cze.i(e);
                    return;
                } catch (InvocationTargetException e2) {
                    cze.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
