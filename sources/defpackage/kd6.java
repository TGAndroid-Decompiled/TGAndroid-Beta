package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class kd6 implements t36 {
    public final t36 a;
    public final jd6 b;

    public kd6(t36 t36Var) {
        cnb cnbVar = cnb.a;
        this.a = t36Var;
        this.b = new jd6(cnb.b, t36Var.d());
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        jd6 jd6Var = this.b;
        k40 a = k40Var.a(jd6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(jd6Var, i, cnb.a, key);
            i += 2;
            a.i(jd6Var, i2, this.a, value);
        }
        a.l(jd6Var);
    }

    @Override
    public final Object c(yvf yvfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        yvf a = yvfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                cnb cnbVar = cnb.a;
                jd6 jd6Var = this.b;
                Object k2 = a.k(jd6Var, i, cnbVar, null);
                int b2 = a.b(jd6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    t36 t36Var = this.a;
                    if (containsKey && !(t36Var.d().e() instanceof kv8)) {
                        k = a.k(jd6Var, b2, t36Var, nr6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(jd6Var, b2, t36Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    jja.j(o40.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final oha d() {
        return this.b;
    }
}
