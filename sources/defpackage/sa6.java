package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class sa6 implements d16 {
    public final d16 a;
    public final ra6 b;

    public sa6(d16 d16Var) {
        xib xibVar = xib.a;
        this.a = d16Var;
        this.b = new ra6(xib.b, d16Var.d());
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        ra6 ra6Var = this.b;
        z30 a = z30Var.a(ra6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(ra6Var, i, xib.a, key);
            i += 2;
            a.i(ra6Var, i2, this.a, value);
        }
        a.l(ra6Var);
    }

    @Override
    public final Object c(qrf qrfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        qrf a = qrfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                xib xibVar = xib.a;
                ra6 ra6Var = this.b;
                Object k2 = a.k(ra6Var, i, xibVar, null);
                int b2 = a.b(ra6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    d16 d16Var = this.a;
                    if (containsKey && !(d16Var.d().e() instanceof ur8)) {
                        k = a.k(ra6Var, b2, d16Var, uo6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(ra6Var, b2, d16Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    cqa.h(z00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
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
