package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
public final class ib6 implements s16 {
    public final s16 a;
    public final hb6 b;

    public ib6(s16 s16Var) {
        skb skbVar = skb.a;
        this.a = s16Var;
        this.b = new hb6(skb.b, s16Var.d());
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        hb6 hb6Var = this.b;
        f40 a = f40Var.a(hb6Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.i(hb6Var, i, skb.a, key);
            i += 2;
            a.i(hb6Var, i2, this.a, value);
        }
        a.l(hb6Var);
    }

    @Override
    public final Object c(ktf ktfVar) {
        Object k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() << 1;
        ktf b = ktfVar.b(d());
        while (true) {
            int c = b.c(d());
            if (c != -1) {
                int i = c + size;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                skb skbVar = skb.a;
                hb6 hb6Var = this.b;
                Object k2 = b.k(hb6Var, i, skbVar, null);
                int c2 = b.c(hb6Var);
                if (c2 == i + 1) {
                    boolean containsKey = linkedHashMap2.containsKey(k2);
                    s16 s16Var = this.a;
                    if (containsKey && !(s16Var.d().e() instanceof kt8)) {
                        k = b.k(hb6Var, c2, s16Var, lp6.a(linkedHashMap2, k2));
                    } else {
                        k = b.k(hb6Var, c2, s16Var, null);
                    }
                    linkedHashMap2.put(k2, k);
                } else {
                    dma.i(f10.h(i, c2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
                }
            } else {
                b.o(d());
                return linkedHashMap;
            }
        }
    }

    @Override
    public final tfa d() {
        return this.b;
    }
}
