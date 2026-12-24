package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class vk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public vk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            ca6 ca6Var = (ca6) entry.getValue();
            List list = (List) this.a.get(ca6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(ca6Var, list);
            }
            list.add((wk2) entry.getKey());
        }
    }

    public static void a(List list, ma6 ma6Var, ca6 ca6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                wk2 wk2Var = (wk2) list.get(size);
                Method method = wk2Var.b;
                try {
                    byte b = wk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, ma6Var, ca6Var);
                            }
                        } else {
                            method.invoke(obj, ma6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    cub.c(e);
                    return;
                } catch (InvocationTargetException e2) {
                    gic.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
