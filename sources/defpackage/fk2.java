package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class fk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public fk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            t96 t96Var = (t96) entry.getValue();
            List list = (List) this.a.get(t96Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(t96Var, list);
            }
            list.add((gk2) entry.getKey());
        }
    }

    public static void a(List list, da6 da6Var, t96 t96Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                gk2 gk2Var = (gk2) list.get(size);
                Method method = gk2Var.b;
                try {
                    byte b = gk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, da6Var, t96Var);
                            }
                        } else {
                            method.invoke(obj, da6Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    wte.l(e);
                    return;
                } catch (InvocationTargetException e2) {
                    wte.i("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
