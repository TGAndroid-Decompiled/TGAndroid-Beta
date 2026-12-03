package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class ta6 implements e16 {
    public final e16 a;
    public final sa6 b;

    public ta6(e16 e16Var) {
        xib xibVar = xib.a;
        this.a = e16Var;
        this.b = new sa6(xib.b, e16Var.d());
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        sa6 sa6Var = this.b;
        a40 a = a40Var.a(sa6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(sa6Var, i, xib.a, key);
            i += 2;
            a.i(sa6Var, i2, this.a, value);
        }
        a.l(sa6Var);
    }

    @Override
    public final Object c(prf prfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        prf a = prfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                xib xibVar = xib.a;
                sa6 sa6Var = this.b;
                Object k2 = a.k(sa6Var, i, xibVar, null);
                int b2 = a.b(sa6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    e16 e16Var = this.a;
                    if (containsKey && !(e16Var.d().e() instanceof ur8)) {
                        k = a.k(sa6Var, b2, e16Var, vo6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(sa6Var, b2, e16Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    cqa.h(a10.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final bea d() {
        return this.b;
    }
}
