package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class s86 implements dz5 {
    public final dz5 a;
    public final r86 b;

    public s86(dz5 dz5Var) {
        bgb bgbVar = bgb.a;
        this.a = dz5Var;
        this.b = new r86(bgb.b, dz5Var.d());
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        r86 r86Var = this.b;
        c40 a = c40Var.a(r86Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(r86Var, i, bgb.a, key);
            i += 2;
            a.i(r86Var, i2, this.a, value);
        }
        a.l(r86Var);
    }

    @Override
    public final Object c(hof hofVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        hof a = hofVar.a(d());
        while (true) {
            int b = a.b(d());
            if (b != -1) {
                int i = b + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                bgb bgbVar = bgb.a;
                r86 r86Var = this.b;
                Object k2 = a.k(r86Var, i, bgbVar, null);
                int b2 = a.b(r86Var);
                if (b2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    dz5 dz5Var = this.a;
                    if (containsKey && !(dz5Var.d().e() instanceof bp8)) {
                        k = a.k(r86Var, b2, dz5Var, um6.a(linkedHashMap2, k2));
                    } else {
                        k = a.k(r86Var, b2, dz5Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    vpa.c(b10.h(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                a.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final hba d() {
        return this.b;
    }
}
