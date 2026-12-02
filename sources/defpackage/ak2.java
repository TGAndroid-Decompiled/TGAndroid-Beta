package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ak2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ak2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            v66 v66Var = (v66) entry.getValue();
            List list = (List) this.a.get(v66Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(v66Var, list);
            }
            list.add((bk2) entry.getKey());
        }
    }

    public static void a(List list, f76 f76Var, v66 v66Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bk2 bk2Var = (bk2) list.get(size);
                Method method = bk2Var.b;
                try {
                    byte b = bk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, f76Var, v66Var);
                            }
                        } else {
                            method.invoke(obj, f76Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    knb.h(e);
                    return;
                } catch (InvocationTargetException e2) {
                    rkc.f("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
