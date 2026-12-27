package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class uj6 implements aa6 {
    public final aa6 a;
    public final tj6 b;

    public uj6(aa6 aa6Var) {
        twb twbVar = twb.a;
        this.a = aa6Var;
        this.b = new tj6(twb.b, aa6Var.d());
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        tj6 tj6Var = this.b;
        s50 a = s50Var.a(tj6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(tj6Var, i, twb.a, key);
            i += 2;
            a.i(tj6Var, i2, this.a, value);
        }
        a.l(tj6Var);
    }

    @Override
    public final Object c(bsh bshVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        bsh b = bshVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c != -1) {
                int i = c + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                twb twbVar = twb.a;
                tj6 tj6Var = this.b;
                Object k2 = b.k(tj6Var, i, twbVar, null);
                int c2 = b.c(tj6Var);
                if (c2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    aa6 aa6Var = this.a;
                    if (containsKey && !(aa6Var.d().e() instanceof o39)) {
                        k = b.k(tj6Var, c2, aa6Var, ny6.a(linkedHashMap2, k2));
                    } else {
                        k = b.k(tj6Var, c2, aa6Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    oga.p(w50.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                b.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final xqa d() {
        return this.b;
    }
}
