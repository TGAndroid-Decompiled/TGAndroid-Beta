package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class ak6 implements ia6 {
    public final ia6 a;
    public final zj6 b;

    public ak6(ia6 ia6Var) {
        axb axbVar = axb.a;
        this.a = ia6Var;
        this.b = new zj6(axb.b, ia6Var.d());
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        zj6 zj6Var = this.b;
        u50 a = u50Var.a(zj6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(zj6Var, i, axb.a, key);
            i += 2;
            a.i(zj6Var, i2, this.a, value);
        }
        a.l(zj6Var);
    }

    @Override
    public final Object c(u8g u8gVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        u8g a = u8gVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                axb axbVar = axb.a;
                zj6 zj6Var = this.b;
                Object k2 = a.k(zj6Var, i, axbVar, null);
                int b2 = a.b(zj6Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    ia6 ia6Var = this.a;
                    if (containsKey && !(ia6Var.d().e() instanceof t39)) {
                        k = a.k(zj6Var, b2, ia6Var, uy6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(zj6Var, b2, ia6Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    vga.n(y50.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final fra d() {
        return this.b;
    }
}
