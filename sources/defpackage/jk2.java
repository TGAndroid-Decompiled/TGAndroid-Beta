package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class jk2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public jk2(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            p86 p86Var = (p86) entry.getValue();
            List list = (List) this.a.get(p86Var);
            if (list == null) {
                list = new ArrayList();
                this.a.put(p86Var, list);
            }
            list.add((kk2) entry.getKey());
        }
    }

    public static void a(List list, z86 z86Var, p86 p86Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                kk2 kk2Var = (kk2) list.get(size);
                Method method = kk2Var.b;
                try {
                    byte b = kk2Var.a;
                    if (b != 0) {
                        if (b != 1) {
                            if (b == 2) {
                                method.invoke(obj, z86Var, p86Var);
                            }
                        } else {
                            method.invoke(obj, z86Var);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e) {
                    xpb.f(e);
                    return;
                } catch (InvocationTargetException e2) {
                    odc.g("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
