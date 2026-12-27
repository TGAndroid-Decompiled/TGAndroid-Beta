package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class tm2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public tm2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            vf6 vf6Var = (vf6) entry.getValue();
            List list = (List) this.a.get(vf6Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(vf6Var, list);
            }
            list.add((um2) entry.getKey());
        }
    }

    public static void a(List list, fg6 fg6Var, vf6 vf6Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                um2 um2Var = (um2) list.get(size);
                Method method = um2Var.b;
                try {
                    byte b = um2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, fg6Var, vf6Var);
                            }
                        } else {
                            method.invoke(obj, fg6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    zwd.j(e);
                    return;
                } catch (InvocationTargetException e2) {
                    zwd.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
