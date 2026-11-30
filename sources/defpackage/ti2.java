package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ti2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public ti2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            a46 a46Var = (a46) entry.getValue();
            List list = (List) this.a.get(a46Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(a46Var, list);
            }
            list.add((ui2) entry.getKey());
        }
    }

    public static void a(List list, k46 k46Var, a46 a46Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ui2 ui2Var = (ui2) list.get(size);
                Method method = ui2Var.b;
                try {
                    byte b = ui2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, k46Var, a46Var);
                            }
                        } else {
                            method.invoke(obj, k46Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    wtb.m(e);
                    return;
                } catch (InvocationTargetException e2) {
                    wtb.j("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
