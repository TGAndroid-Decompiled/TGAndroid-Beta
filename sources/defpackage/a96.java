package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class a96 implements lz5 {
    public final lz5 a;
    public final z86 b;

    public a96(lz5 lz5Var) {
        ygb ygbVar = ygb.a;
        this.a = lz5Var;
        this.b = new z86(ygb.b, lz5Var.d());
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        z86 z86Var = this.b;
        c30 a = c30Var.a(z86Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(z86Var, i, ygb.a, key);
            i += 2;
            a.i(z86Var, i2, this.a, value);
        }
        a.l(z86Var);
    }

    @Override
    public final Object c(npf npfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        npf a = npfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                ygb ygbVar = ygb.a;
                z86 z86Var = this.b;
                Object k2 = a.k(z86Var, i, ygbVar, null);
                int b2 = a.b(z86Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    lz5 lz5Var = this.a;
                    if (containsKey && !(lz5Var.d().e() instanceof aq8)) {
                        k = a.k(z86Var, b2, lz5Var, dn6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(z86Var, b2, lz5Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    qja.h(b00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final hca d() {
        return this.b;
    }
}
