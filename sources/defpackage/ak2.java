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
            f76 f76Var = (f76) entry.getValue();
            List list = (List) this.a.get(f76Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(f76Var, list);
            }
            list.add((bk2) entry.getKey());
        }
    }

    public static void a(List list, p76 p76Var, f76 f76Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bk2 bk2Var = (bk2) list.get(size);
                Method method = bk2Var.b;
                try {
                    byte b = bk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, p76Var, f76Var);
                            }
                        } else {
                            method.invoke(obj, p76Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    xob.d(e);
                    return;
                } catch (InvocationTargetException e2) {
                    ucc.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
