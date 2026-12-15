package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class nd6 implements w36 {
    public final w36 a;
    public final md6 b;

    public nd6(w36 w36Var) {
        hnb hnbVar = hnb.a;
        this.a = w36Var;
        this.b = new md6(hnb.b, w36Var.d());
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        md6 md6Var = this.b;
        k40 a = k40Var.a(md6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(md6Var, i, hnb.a, key);
            i += 2;
            a.i(md6Var, i2, this.a, value);
        }
        a.l(md6Var);
    }

    @Override
    public final Object c(cwf cwfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        cwf a = cwfVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                hnb hnbVar = hnb.a;
                md6 md6Var = this.b;
                Object k2 = a.k(md6Var, i, hnbVar, null);
                int b2 = a.b(md6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    w36 w36Var = this.a;
                    if (containsKey && !(w36Var.d().e() instanceof nv8)) {
                        k = a.k(md6Var, b2, w36Var, qr6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(md6Var, b2, w36Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    mja.j(o40.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final rha d() {
        return this.b;
    }
}
