package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class sj2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public sj2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            v46 v46Var = (v46) entry.getValue();
            List list = (List) this.a.get(v46Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(v46Var, list);
            }
            list.add((tj2) entry.getKey());
        }
    }

    public static void a(List list, f56 f56Var, v46 v46Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                tj2 tj2Var = (tj2) list.get(size);
                Method method = tj2Var.b;
                try {
                    byte b = tj2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, f56Var, v46Var);
                            }
                        } else {
                            method.invoke(obj, f56Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    okb.i(e);
                    return;
                } catch (InvocationTargetException e2) {
                    okb.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
