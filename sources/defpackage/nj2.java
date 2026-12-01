package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class nj2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public nj2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            a66 a66Var = (a66) entry.getValue();
            List list = (List) this.a.get(a66Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(a66Var, list);
            }
            list.add((oj2) entry.getKey());
        }
    }

    public static void a(List list, k66 k66Var, a66 a66Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oj2 oj2Var = (oj2) list.get(size);
                Method method = oj2Var.b;
                try {
                    byte b = oj2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, k66Var, a66Var);
                            }
                        } else {
                            method.invoke(obj, k66Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    rmb.h(e);
                    return;
                } catch (InvocationTargetException e2) {
                    nic.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
