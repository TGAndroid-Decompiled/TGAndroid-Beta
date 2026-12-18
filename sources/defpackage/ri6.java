package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class ri6 implements a96 {
    public final a96 a;
    public final qi6 b;

    public ri6(a96 a96Var) {
        zub zubVar = zub.a;
        this.a = a96Var;
        this.b = new qi6(zub.b, a96Var.d());
    }

    @Override
    public final void b(u40 u40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        qi6 qi6Var = this.b;
        u40 a = u40Var.a(qi6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(qi6Var, i, zub.a, key);
            i += 2;
            a.i(qi6Var, i2, this.a, value);
        }
        a.l(qi6Var);
    }

    @Override
    public final Object c(i6g i6gVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        i6g a = i6gVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                zub zubVar = zub.a;
                qi6 qi6Var = this.b;
                Object k2 = a.k(qi6Var, i, zubVar, null);
                int b2 = a.b(qi6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    a96 a96Var = this.a;
                    if (containsKey && !(a96Var.d().e() instanceof g29)) {
                        k = a.k(qi6Var, b2, a96Var, kx6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(qi6Var, b2, a96Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    ffa.l(y40.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final opa d() {
        return this.b;
    }
}
