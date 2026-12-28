package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class pd6 implements d46 {
    public final d46 a;
    public final od6 b;

    public pd6(d46 d46Var) {
        flb flbVar = flb.a;
        this.a = d46Var;
        this.b = new od6(flb.b, d46Var.d());
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        od6 od6Var = this.b;
        d50 a = d50Var.a(od6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(od6Var, i, flb.a, key);
            i += 2;
            a.i(od6Var, i2, this.a, value);
        }
        a.l(od6Var);
    }

    @Override
    public final Object c(iii iiiVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        iii a = iiiVar.a(d());
        while (true) {
            int c = a.c(d());
            if (c != -1) {
                int i = c + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                flb flbVar = flb.a;
                od6 od6Var = this.b;
                Object k2 = a.k(od6Var, i, flbVar, null);
                int c2 = a.c(od6Var);
                if (c2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    d46 d46Var = this.a;
                    if (containsKey && !(d46Var.d().e() instanceof bv8)) {
                        k = a.k(od6Var, c2, d46Var, pr6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(od6Var, c2, d46Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    t6a.o(h50.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final uga d() {
        return this.b;
    }
}
