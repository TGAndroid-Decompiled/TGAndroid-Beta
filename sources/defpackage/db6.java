package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class db6 implements n16 {
    public final n16 a;
    public final cb6 b;

    public db6(n16 n16Var) {
        kkb kkbVar = kkb.a;
        this.a = n16Var;
        this.b = new cb6(kkb.b, n16Var.d());
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        cb6 cb6Var = this.b;
        a40 a = a40Var.a(cb6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(cb6Var, i, kkb.a, key);
            i += 2;
            a.i(cb6Var, i2, this.a, value);
        }
        a.l(cb6Var);
    }

    @Override
    public final Object c(etf etfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        etf a = etfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                kkb kkbVar = kkb.a;
                cb6 cb6Var = this.b;
                Object k2 = a.k(cb6Var, i, kkbVar, null);
                int b2 = a.b(cb6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    n16 n16Var = this.a;
                    if (containsKey && !(n16Var.d().e() instanceof et8)) {
                        k = a.k(cb6Var, b2, n16Var, fp6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(cb6Var, b2, n16Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    rla.j(a10.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final ifa d() {
        return this.b;
    }
}
