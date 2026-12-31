package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ui2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ui2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            m66 m66Var = (m66) entry.getValue();
            List list = (List) this.a.get(m66Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(m66Var, list);
            }
            list.add((vi2) entry.getKey());
        }
    }

    public static void a(List list, w66 w66Var, m66 m66Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                vi2 vi2Var = (vi2) list.get(size);
                Method method = vi2Var.b;
                try {
                    byte b = vi2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, w66Var, m66Var);
                            }
                        } else {
                            method.invoke(obj, w66Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    une.c(e);
                    return;
                } catch (InvocationTargetException e2) {
                    v8f.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
