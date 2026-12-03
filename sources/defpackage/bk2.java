package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class bk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public bk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            w66 w66Var = (w66) entry.getValue();
            List list = (List) this.a.get(w66Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(w66Var, list);
            }
            list.add((ck2) entry.getKey());
        }
    }

    public static void a(List list, g76 g76Var, w66 w66Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ck2 ck2Var = (ck2) list.get(size);
                Method method = ck2Var.b;
                try {
                    byte b = ck2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, g76Var, w66Var);
                            }
                        } else {
                            method.invoke(obj, g76Var);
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
