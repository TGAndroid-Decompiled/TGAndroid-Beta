package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class bn2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public bn2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            dg6 dg6Var = (dg6) entry.getValue();
            List list = (List) this.a.get(dg6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(dg6Var, list);
            }
            list.add((cn2) entry.getKey());
        }
    }

    public static void a(List list, ng6 ng6Var, dg6 dg6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                cn2 cn2Var = (cn2) list.get(size);
                Method method = cn2Var.b;
                try {
                    byte b = cn2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, ng6Var, dg6Var);
                            }
                        } else {
                            method.invoke(obj, ng6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    w5c.m(e);
                    return;
                } catch (InvocationTargetException e2) {
                    w5c.i("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
