package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class ra6 implements c16 {
    public final c16 a;
    public final qa6 b;

    public ra6(c16 c16Var) {
        wib wibVar = wib.a;
        this.a = c16Var;
        this.b = new qa6(wib.b, c16Var.d());
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        qa6 qa6Var = this.b;
        z30 a = z30Var.a(qa6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(qa6Var, i, wib.a, key);
            i += 2;
            a.i(qa6Var, i2, this.a, value);
        }
        a.l(qa6Var);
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
                wib wibVar = wib.a;
                qa6 qa6Var = this.b;
                Object k2 = a.k(qa6Var, i, wibVar, null);
                int b2 = a.b(qa6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    c16 c16Var = this.a;
                    if (containsKey && !(c16Var.d().e() instanceof tr8)) {
                        k = a.k(qa6Var, b2, c16Var, to6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(qa6Var, b2, c16Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    bqa.h(z00.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final aea d() {
        return this.b;
    }
}
