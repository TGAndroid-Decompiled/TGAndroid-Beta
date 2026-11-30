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
            d56 d56Var = (d56) entry.getValue();
            List list = (List) this.a.get(d56Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(d56Var, list);
            }
            list.add((vi2) entry.getKey());
        }
    }

    public static void a(List list, n56 n56Var, d56 d56Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                vi2 vi2Var = (vi2) list.get(size);
                Method method = vi2Var.b;
                try {
                    byte b = vi2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, n56Var, d56Var);
                            }
                        } else {
                            method.invoke(obj, n56Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    llb.h(e);
                    return;
                } catch (InvocationTargetException e2) {
                    fhc.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
